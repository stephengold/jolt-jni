/*
Copyright (c) 2026 Stephen Gold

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

import com.github.stephengold.joltjni.readonly.ConstSolvedContactManifold;
import com.github.stephengold.joltjni.readonly.RVec3Arg;
import com.github.stephengold.joltjni.readonly.Vec3Arg;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;

/**
 * Summarize the impulses applied to resolve a contact during a collision step.
 *
 * @author Stephen Gold sgold@sonic.net
 */
public class SolvedContactManifold
        extends JoltPhysicsObject
        implements ConstSolvedContactManifold {
    // *************************************************************************
    // constructors

    /**
     * Instantiate a default estimate.
     */
    public SolvedContactManifold() {
        long manifoldVa = createDefault();
        setVirtualAddress(manifoldVa, () -> free(manifoldVa));
    }

    /**
     * Instantiate a copy of the specified estimate.
     *
     * @param original the estimate to copy (not {@code null}, unaffected)
     */
    public SolvedContactManifold(ConstSolvedContactManifold original) {
        long originalVa = original.targetVa();
        long copyVa = createCopy(originalVa);
        setVirtualAddress(copyVa, () -> free(copyVa));
    }
    // *************************************************************************
    // new methods exposed

    /**
     * Copy the argument to the current manifold.
     *
     * @param source the estimate to copy (not {@code null}, unaffected)
     */
    public void set(ConstSolvedContactManifold source) {
        long targetVa = va();
        long sourceVa = source.targetVa();
        assign(targetVa, sourceVa);
    }

    /**
     * Alter the angular friction impulse applied to body 2 along
     * {@code mWorldSpaceNormal}. (native attribute: mAngularFrictionImpulse)
     *
     * @param impulse the desired impulse (in kilogram.meters^2 per second,
     * default=0)
     */
    public void setAngularFrictionImpulse(float impulse) {
        long manifoldVa = va();
        setAngularFrictionImpulse(manifoldVa, impulse);
    }

    /**
     * Alter the total angular impulse applied to body 1 around its center of
     * mass. (native attribute: mAngularImpulse1)
     *
     * @param impulse the desired impulse (in kilogram.meters^2 per second,
     * default=(0,0,0))
     */
    public void setAngularImpulse1(Vec3Arg impulse) {
        long manifoldVa = va();
        float jx = impulse.getX();
        float jy = impulse.getY();
        float jz = impulse.getZ();
        setAngularImpulse1(manifoldVa, jx, jy, jz);
    }

    /**
     * Alter the total angular impulse applied to body 2 around its center of
     * mass. (native attribute: mAngularImpulse2)
     *
     * @param impulse the desired impulse (in kilogram.meters^2 per second,
     * default=(0,0,0))
     */
    public void setAngularImpulse2(Vec3Arg impulse) {
        long manifoldVa = va();
        float jx = impulse.getX();
        float jy = impulse.getY();
        float jz = impulse.getZ();
        setAngularImpulse2(manifoldVa, jx, jy, jz);
    }

    /**
     * Alter the (linear) friction impulse applied to body 2 at
     * {@code mFrictionPoint}. (native attribute: mFrictionImpulse)
     *
     * @param impulse the desired impulse (in kilogram.meters per second,
     * default=(0,0,0))
     */
    public void setFrictionImpulse(Vec3Arg impulse) {
        long manifoldVa = va();
        float ix = impulse.getX();
        float iy = impulse.getY();
        float iz = impulse.getZ();
        setFrictionImpulse(manifoldVa, ix, iy, iz);
    }

    /**
     * Alter the location where friction is applied. (native attribute:
     * mFrictionPoint)
     *
     * @param location the desired location (in system coordinates,
     * default=(0,0,0))
     */
    public void setFrictionPoint(RVec3Arg location) {
        long manifoldVa = va();
        double xx = location.xx();
        double yy = location.yy();
        double zz = location.zz();
        setFrictionPoint(manifoldVa, xx, yy, zz);
    }

    /**
     * Alter the total (linear) impulse applied to body 2. (native attribute:
     * mLinearImpulse)
     *
     * @param impulse the desired total impulse (in kilogram.meters per second,
     * in system coordinates, default=(0,0,0))
     */
    public void setLinearImpulse(Vec3Arg impulse) {
        long manifoldVa = va();
        float ix = impulse.getX();
        float iy = impulse.getY();
        float iz = impulse.getZ();
        setLinearImpulse(manifoldVa, ix, iy, iz);
    }

    /**
     * Alter which sub-shape of body 1 formed this manifold. (native attribute:
     * mSubShapeID1)
     *
     * @param id the desired ID
     */
    public void setSubShapeId1(int id) {
        long manifoldVa = va();
        setSubShapeId1(manifoldVa, id);
    }

    /**
     * Alter which sub-shape of body 2 formed this manifold. (native attribute:
     * mSubShapeID2)
     *
     * @param id the desired ID
     */
    public void setSubShapeId2(int id) {
        long manifoldVa = va();
        setSubShapeId2(manifoldVa, id);
    }

    /**
     * Alter the normal direction pointing from body 1 to body 2. (native
     * attribute: mWorldSpaceNormal)
     *
     * @param normal the desired direction vector (in system coordinates,
     * default=(0,0,0))
     */
    public void setWorldSpaceNormal(Vec3Arg normal) {
        long manifoldVa = va();
        float nx = normal.getX();
        float ny = normal.getY();
        float nz = normal.getZ();
        setWorldSpaceNormal(manifoldVa, nx, ny, nz);
    }
    // *************************************************************************
    // ConstSolvedContactManifold methods

    /**
     * Return the number of relative contact points. The manifold is unaffected.
     *
     * @return the count (&ge;0)
     */
    public int countRelativeContactPoints() {
        long manifoldVa = va();
        int result = countRelativeContactPoints(manifoldVa);

        return result;
    }

    /**
     * Return the angular friction impulse applied to body 2 along
     * {@code mWorldSpaceNormal}. The manifold is unaffected. (native attribute:
     * mAngularFrictionImpulse)
     *
     * @return the impulse magnitude (in kilogram.meters^2 per second)
     */
    @Override
    public float getAngularFrictionImpulse() {
        long manifoldVa = va();
        float result = getAngularFrictionImpulse(manifoldVa);

        return result;
    }

    /**
     * Copy the total angular impulse applied to body 1 around its center of
     * mass. The manifold is unaffected. (native attribute: mAngularImpulse1)
     *
     * @return the impulse vector (in kilogram.meters^2 per second)
     */
    @Override
    public Vec3 getAngularImpulse1() {
        long manifoldVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getAngularImpulse1(manifoldVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the total angular impulse applied to body 2 around its center of
     * mass. The manifold is unaffected. (native attribute: mAngularImpulse2)
     *
     * @return the impulse vector (in kilogram.meters^2 per second)
     */
    @Override
    public Vec3 getAngularImpulse2() {
        long manifoldVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getAngularImpulse2(manifoldVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the (linear) friction impulse applied to body 2 at
     * {@code mFrictionPoint}. The manifold is unaffected. (native attribute:
     * mFrictionImpulse)
     *
     * @return the impulse vector (in kilogram.meters per second)
     */
    @Override
    public Vec3 getFrictionImpulse() {
        long manifoldVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getFrictionImpulse(manifoldVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the location where friction is applied. The manifold is unaffected.
     * (native attribute: mFrictionPoint)
     *
     * @return the location vector (in system coordinates)
     */
    @Override
    public RVec3 getFrictionPoint() {
        long manifoldVa = va();
        DoubleBuffer storeDoubles = Temporaries.doubleBuffer1.get();
        getFrictionPoint(manifoldVa, storeDoubles);
        RVec3 result = new RVec3(storeDoubles);

        return result;
    }

    /**
     * Copy the total (linear) impulse applied to body 2. The manifold is
     * unaffected. (native attribute: mLinearImpulse)
     *
     * @return the desired total impulse (in kilogram.meters per second, in
     * system coordinates)
     */
    @Override
    public Vec3 getLinearImpulse() {
        long manifoldVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getLinearImpulse(manifoldVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the specified relative contact point. The manifold is unaffected.
     * (native attribute: mRelativeContactPoints)
     *
     * @param index which contact point to copy (&ge;0)
     * @return a new object with XYZ containing the contact offset (in system
     * coordinates relative to {@code mFrictionPoint}) and W containing the
     * impulse applied to body 2 (in kilogram.meters per second along
     * {@code mWorldSpaceNormal}, positive pushes bodies apart)
     */
    @Override
    public Vec4 getRelativeContactPoint(int index) {
        long manifoldVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getRelativeContactPoint(manifoldVa, index, storeFloats);
        Vec4 result = new Vec4(storeFloats);

        return result;
    }

    /**
     * Return which sub-shape of body 1 formed this manifold. The manifold is
     * unaffected. (native attribute: mSubShapeID1)
     *
     * @return the sub-shape ID
     */
    @Override
    public int getSubShapeId1() {
        long manifoldVa = va();
        int result = getSubShapeId1(manifoldVa);

        return result;
    }

    /**
     * Return which sub-shape of body 2 formed this manifold. The manifold is
     * unaffected. (native attribute: mSubShapeID2)
     *
     * @return the sub-shape ID
     */
    @Override
    public int getSubShapeId2() {
        long manifoldVa = va();
        int result = getSubShapeId2(manifoldVa);

        return result;
    }

    /**
     * Copy the normal direction pointing from body 1 to body 2. The manifold is
     * unaffected. (native attribute: mWorldSpaceNormal)
     *
     * @return the direction vector (in system coordinates)
     */
    @Override
    public Vec3 getWorldSpaceNormal() {
        long manifoldVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getWorldSpaceNormal(manifoldVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }
    // *************************************************************************
    // native private methods

    native private static void assign(long targetVa, long sourceVa);

    native private static int countRelativeContactPoints(long manifoldVa);

    native private static long createCopy(long originalVa);

    native private static long createDefault();

    native private static void free(long manifoldVa);

    native private static float getAngularFrictionImpulse(long manifoldVa);

    native private static void getAngularImpulse1(
            long manifoldVa, FloatBuffer storeFloats);

    native private static void getAngularImpulse2(
            long manifoldVa, FloatBuffer storeFloats);

    native private static void getFrictionImpulse(
            long manifoldVa, FloatBuffer storeFloats);

    native private static void getFrictionPoint(
            long manifoldVa, DoubleBuffer storeDoubles);

    native private static void getLinearImpulse(
            long manifoldVa, FloatBuffer storeFloats);

    native private static void getRelativeContactPoint(
            long manifoldVa, int index, FloatBuffer storeFloats);

    native private static int getSubShapeId1(long manifoldVa);

    native private static int getSubShapeId2(long manifoldVa);

    native private static void getWorldSpaceNormal(
            long manifoldVa, FloatBuffer storeFloats);

    native private static void setAngularFrictionImpulse(
            long manifoldVa, float impulse);

    native private static void setAngularImpulse1(
            long manifoldVa, float jx, float jy, float jz);

    native private static void setAngularImpulse2(
            long manifoldVa, float jx, float jy, float jz);

    native private static void setFrictionImpulse(
            long manifoldVa, float ix, float iy, float iz);

    native private static void setFrictionPoint(
            long manifoldVa, double xx, double yy, double zz);

    native private static void setLinearImpulse(
            long manifoldVa, float ix, float iy, float iz);

    native private static void setSubShapeId1(long manifoldVa, int id);

    native private static void setSubShapeId2(long manifoldVa, int id);

    native private static void setWorldSpaceNormal(
            long manifoldVa, float nx, float ny, float nz);
}
