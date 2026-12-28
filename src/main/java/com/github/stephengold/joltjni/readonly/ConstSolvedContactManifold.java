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
package com.github.stephengold.joltjni.readonly;

import com.github.stephengold.joltjni.RVec3;
import com.github.stephengold.joltjni.Vec3;
import com.github.stephengold.joltjni.Vec4;

/**
 * Read-only access to a {@code SolvedContactManifold}. (native type: const
 * SolvedContactManifold)
 *
 * @author Stephen Gold sgold@sonic.net
 */
public interface ConstSolvedContactManifold extends ConstJoltPhysicsObject {
    /**
     * Return the angular friction impulse applied to body 2 along
     * {@code mWorldSpaceNormal}. The manifold is unaffected.
     *
     * @return the impulse magnitude (in kilogram.meters^2 per second)
     */
    float getAngularFrictionImpulse();

    /**
     * Copy the total angular impulse applied to body 1 around its center of
     * mass. The manifold is unaffected.
     *
     * @return the impulse vector (in kilogram.meters^2 per second)
     */
    Vec3 getAngularImpulse1();

    /**
     * Copy the total angular impulse applied to body 2 around its center of
     * mass. The manifold is unaffected.
     *
     * @return the impulse vector (in kilogram.meters^2 per second)
     */
    Vec3 getAngularImpulse2();

    /**
     * Copy the (linear) friction impulse applied to body 2 at
     * {@code mFrictionPoint}. The manifold is unaffected.
     *
     * @return the impulse vector (in kilogram.meters per second)
     */
    Vec3 getFrictionImpulse();

    /**
     * Copy the location where friction is applied. The manifold is unaffected.
     *
     * @return the location vector (in system coordinates)
     */
    RVec3 getFrictionPoint();

    /**
     * Copy the total (linear) impulse applied to body 2. The manifold is
     * unaffected.
     *
     * @return the desired total impulse (in kilogram.meters per second, in
     * system coordinates)
     */
    Vec3 getLinearImpulse();

    /**
     * Copy the specified relative contact point. The manifold is unaffected.
     *
     * @param index which contact point to copy (&ge;0)
     * @return a new object with XYZ containing the contact offset (in system
     * coordinates relative to {@code mFrictionPoint}) and W containing the
     * impulse applied to body 2 (in kilogram.meters per second along
     * {@code mWorldSpaceNormal}, positive pushes bodies apart)
     */
    Vec4 getRelativeContactPoint(int index);

    /**
     * Return which sub-shape of body 1 formed this manifold. The manifold is
     * unaffected.
     *
     * @return the sub-shape ID
     */
    int getSubShapeId1();

    /**
     * Return which sub-shape of body 2 formed this manifold. The manifold is
     * unaffected.
     *
     * @return the sub-shape ID
     */
    int getSubShapeId2();

    /**
     * Copy the normal direction pointing from body 1 to body 2. The manifold is
     * unaffected.
     *
     * @return the direction vector (in system coordinates)
     */
    Vec3 getWorldSpaceNormal();
}
