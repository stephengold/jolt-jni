/*
Copyright (c) 2024-2027 Stephen Gold

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
 */
package com.github.stephengold.joltjni;

import com.github.stephengold.joltjni.readonly.ConstRayCast;
import com.github.stephengold.joltjni.readonly.Vec3Arg;
import java.nio.FloatBuffer;

/**
 * A ray cast with a single-precision start location.
 *
 * @author Stephen Gold sgold@sonic.net
 */
public class RayCast extends JoltPhysicsObject implements ConstRayCast {
    // *************************************************************************
    // constructors

    /**
     * Instantiate a ray cast with the specified endpoints.
     *
     * @param startX the desired X coordinate of the start location
     * @param startY the desired Y coordinate of the start location
     * @param startZ the desired Z coordinate of the start location
     * @param dx the X component of the end offset from the start
     * @param dy the Y component of the end offset from the start
     * @param dz the Z component of the end offset from the start
     */
    public RayCast(float startX, float startY, float startZ,
            float dx, float dy, float dz) {
        long raycastVa = createRayCast(startX, startY, startZ, dx, dy, dz);
        setVirtualAddress(raycastVa, () -> free(raycastVa));
    }

    /**
     * Instantiate a ray cast with the specified endpoints.
     *
     * @param startLocation the desired start location (not {@code null},
     * unaffected)
     * @param offset the desired end offset from the start (not {@code null},
     * unaffected)
     */
    public RayCast(Vec3Arg startLocation, Vec3Arg offset) {
        float startX = startLocation.getX();
        float startY = startLocation.getY();
        float startZ = startLocation.getZ();
        float dx = offset.getX();
        float dy = offset.getY();
        float dz = offset.getZ();
        long raycastVa = createRayCast(startX, startY, startZ, dx, dy, dz);
        setVirtualAddress(raycastVa, () -> free(raycastVa));
    }
    // *************************************************************************
    // new methods exposed
    // *************************************************************************
    // ConstRayCast methods

    /**
     * Copy the end offset. The ray cast is unaffected. (native attribute:
     * mDirection)
     *
     * @return a new offset vector (relative to the start location)
     */
    @Override
    public Vec3 getDirection() {
        long raycastVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getDirection(raycastVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the start location. The ray cast is unaffected. (native attribute:
     * mOrigin)
     *
     * @return a new location vector
     */
    @Override
    public Vec3 getOrigin() {
        long raycastVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getOrigin(raycastVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Return a point on the ray with the specified fraction. The ray cast is
     * unaffected.
     *
     * @param fraction (0&rarr;start of ray, 1&rarr;end of ray)
     * @return a new location vector
     */
    @Override
    public Vec3 getPointOnRay(float fraction) {
        long raycastVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getPointOnRay(raycastVa, fraction, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }
    // *************************************************************************
    // native private methods

    native private static long createRayCast(float startX, float startY,
            float startZ, float dx, float dy, float dz);

    native private static void free(long raycastVa);

    native private static void getDirection(
            long raycastVa, FloatBuffer storeFloats);

    native private static void getOrigin(
            long raycastVa, FloatBuffer storeFloats);

    native private static void getPointOnRay(
            long raycastVa, float fraction, FloatBuffer storeFloats);
}
