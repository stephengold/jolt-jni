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

import com.github.stephengold.joltjni.Vec3;

/**
 * Read-only access to a {@code CollisionEstimationResult}. (native type: const
 * ContactManifold)
 *
 * @author Stephen Gold sgold@sonic.net
 */
public interface ConstCollisionEstimationResult extends ConstJoltPhysicsObject {
    /**
     * Return the number of contact impulses. The estimate is unaffected.
     *
     * @return the count (&ge;0)
     */
    int countContactImpulses();

    /**
     * Return the angular friction impulse. The estimate is unaffected.
     *
     * @return the impulse value (in kilogram.meters per second)
     */
    float getAngularFrictionImpulse();

    /**
     * Copy the angular velocity of body 1. The estimate is unaffected.
     *
     * @return a new velocity vector (in radians per second, in system
     * coordinates)
     */
    Vec3 getAngularVelocity1();

    /**
     * Copy the angular velocity of body 1. The estimate is unaffected.
     *
     * @param storeResult storage for the velocity (in radians per second, in
     * system coordinates, not {@code null}, modified)
     */
    void getAngularVelocity1(Vec3 storeResult);

    /**
     * Copy the angular velocity of body 2. The estimate is unaffected.
     *
     * @return a new velocity vector (in radians per second, in system
     * coordinates)
     */
    Vec3 getAngularVelocity2();

    /**
     * Copy the angular velocity of body 2. The estimate is unaffected.
     *
     * @param storeResult storage for the velocity (in radians per second, in
     * system coordinates, not {@code null}, modified)
     */
    void getAngularVelocity2(Vec3 storeResult);

    /**
     * Return the impulse of the specified contact. The estimate is unaffected.
     *
     * @param index which contact (&ge;0)
     * @return the impulse (in kilogram.meters per second)
     */
    float getContactImpulse(int index);

    /**
     * Copy the impulses to an array. The estimate is unaffected.
     *
     * @return a new array of impulses (in kilogram.meters per second)
     */
    float[] getContactImpulses();

    /**
     * Copy the (linear) friction impulse. The estimate is unaffected.
     *
     * @return a new impulse vector (in kilogram.meters^2 per second, in system
     * coordinates)
     */
    Vec3 getFrictionImpulse();

    /**
     * Copy the offset where friction is applied relative to the base offset of
     * the manifold. The estimate is unaffected. (native attribute:
     * mFrictionPoint)
     *
     * @return the offset (in meters)
     */
    Vec3 getFrictionPoint();

    /**
     * Copy the offset where friction is applied relative to the base offset of
     * the manifold. The estimate is unaffected. (native attribute:
     * mFrictionPoint)
     *
     * @param storeResult storage for the offset (in meters, not {@code null},
     * modified)
     */
    void getFrictionPoint(Vec3 storeResult);

    /**
     * Copy the (linear) friction impulse. The estimate is unaffected.
     *
     * @param storeResult storage for the impulse (in kilogram.meters^2 per
     * second, in system coordinates, not {@code null}, modified)
     */
    void getFrictionImpulse(Vec3 storeResult);

    /**
     * Copy the linear velocity of body 1. The estimate is unaffected.
     *
     * @return a new velocity vector (in meters per second, in system
     * coordinates)
     */
    Vec3 getLinearVelocity1();

    /**
     * Copy the linear velocity of body 1. The estimate is unaffected.
     *
     * @param storeResult storage for the velocity (in meters per second, in
     * system coordinates, not {@code null}, modified)
     */
    void getLinearVelocity1(Vec3 storeResult);

    /**
     * Copy the linear velocity of body 2. The estimate is unaffected.
     *
     * @return a new velocity vector (in meters per second, in system
     * coordinates)
     */
    Vec3 getLinearVelocity2();

    /**
     * Copy the linear velocity of body 2. The estimate is unaffected.
     *
     * @param storeResult storage for the velocity (in meters per second, in
     * system coordinates, not {@code null}, modified)
     */
    void getLinearVelocity2(Vec3 storeResult);
}
