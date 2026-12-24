/*
Copyright (c) 2025-2026 Stephen Gold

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

import com.github.stephengold.joltjni.readonly.ConstCollisionEstimationResult;
import com.github.stephengold.joltjni.readonly.Vec3Arg;
import java.nio.FloatBuffer;

/**
 * Store estimates of the contact and friction impulses associated with a
 * collision, along with the resulting body velocities.
 *
 * @author Stephen Gold sgold@sonic.net
 */
public class CollisionEstimationResult
        extends JoltPhysicsObject
        implements ConstCollisionEstimationResult {
    // *************************************************************************
    // constructors

    /**
     * Instantiate a default estimate.
     */
    public CollisionEstimationResult() {
        long estimateVa = createDefault();
        setVirtualAddress(estimateVa, () -> free(estimateVa));
    }

    /**
     * Instantiate a copy of the specified estimate.
     *
     * @param original the estimate to copy (not {@code null}, unaffected)
     */
    public CollisionEstimationResult(ConstCollisionEstimationResult original) {
        long originalVa = original.targetVa();
        long copyVa = createCopy(originalVa);
        setVirtualAddress(copyVa, () -> free(copyVa));
    }
    // *************************************************************************
    // new methods exposed

    /**
     * Append a contact impulse.
     *
     * @param impulse the desired impulse (in kilogram.meters per second)
     */
    public void appendContactImpulse(float impulse) {
        long estimateVa = va();
        appendContactImpulse(estimateVa, impulse);
    }

    /**
     * Clear all contact impulses. (native attribute: mContactImpulse)
     */
    public void clearContactImpulses() {
        long estimateVa = va();
        clearContactImpulses(estimateVa);
    }

    /**
     * Copy the argument to the current estimate.
     *
     * @param source the estimate to copy (not {@code null}, unaffected)
     */
    public void set(ConstCollisionEstimationResult source) {
        long targetVa = va();
        long sourceVa = source.targetVa();
        assign(targetVa, sourceVa);
    }

    /**
     * Alter the angular friction impulse. (native attribute:
     * mAngularFrictionImpulse)
     *
     * @param impulse the desired impulse value (in kilogram.meters per second,
     * default=0)
     */
    public void setAngularFrictionImpulse(float impulse) {
        long estimateVa = va();
        setAngularFrictionImpulse(estimateVa, impulse);
    }

    /**
     * Alter the angular velocity of body 1. (native attribute:
     * mAngularVelocity1)
     *
     * @param w the desired velocity vector (in radians per second, in system
     * coordinates, default=(0,0,0))
     */
    public void setAngularVelocity1(Vec3Arg w) {
        long estimateVa = va();
        float wx = w.getX();
        float wy = w.getY();
        float wz = w.getZ();
        setAngularVelocity1(estimateVa, wx, wy, wz);
    }

    /**
     * Alter the angular velocity of body 2. (native attribute:
     * mAngularVelocity2)
     *
     * @param w the desired velocity vector (in radians per second, in system
     * coordinates, default=(0,0,0))
     */
    public void setAngularVelocity2(Vec3Arg w) {
        long estimateVa = va();
        float wx = w.getX();
        float wy = w.getY();
        float wz = w.getZ();
        setAngularVelocity2(estimateVa, wx, wy, wz);
    }

    /**
     * Alter the impulse of the specified contact. (native attribute:
     * mContactImpulse)
     *
     * @param index which contact (&ge;0)
     * @param impulse the desired impulse (in kilogram.meters per second)
     */
    public void setContactImpulse(int index, float impulse) {
        long estimateVa = va();
        setContactImpulse(estimateVa, index, impulse);
    }

    /**
     * Alter the (linear) friction impulse. (native attribute: mFrictionImpulse)
     *
     * @param impulse the desired impulse (in kilogram.meters^2 per second, in
     * system coordinates, default=(0,0,0)))
     */
    public void setFrictionImpulse(Vec3Arg impulse) {
        long estimateVa = va();
        float ix = impulse.getX();
        float iy = impulse.getY();
        float iz = impulse.getZ();
        setFrictionImpulse(estimateVa, ix, iy, iz);
    }

    /**
     * Alter the offset where friction is applied relative to the base offset of
     * the manifold. (native attribute: mFrictionPoint)
     *
     * @param offset the desired offset (in meters, default=(0,0,0))
     */
    public void setFrictionPoint(Vec3Arg offset) {
        long estimateVa = va();
        float dx = offset.getX();
        float dy = offset.getY();
        float dz = offset.getZ();
        setFrictionPoint(estimateVa, dx, dy, dz);
    }

    /**
     * Alter the linear velocity of body 1. (native attribute: mLinearVelocity1)
     *
     * @param velocity the desired velocity vector (meters per second in system
     * coordinates, default=(0,0,0)))
     */
    public void setLinearVelocity1(Vec3Arg velocity) {
        long estimateVa = va();
        float vx = velocity.getX();
        float vy = velocity.getY();
        float vz = velocity.getZ();
        setLinearVelocity1(estimateVa, vx, vy, vz);
    }

    /**
     * Alter the linear velocity of body 2. (native attribute: mLinearVelocity1)
     *
     * @param velocity the desired velocity vector (meters per second in system
     * coordinates, default=(0,0,0)))
     */
    public void setLinearVelocity2(Vec3Arg velocity) {
        long estimateVa = va();
        float vx = velocity.getX();
        float vy = velocity.getY();
        float vz = velocity.getZ();
        setLinearVelocity2(estimateVa, vx, vy, vz);
    }
    // *************************************************************************
    // ConstCollisionEstimationResult methods

    /**
     * Return the number of contact impulses. The estimate is unaffected.
     *
     * @return the count (&ge;0)
     */
    @Override
    public int countContactImpulses() {
        long estimateVa = va();
        int result = countContactImpulses(estimateVa);

        return result;
    }

    /**
     * Return the angular friction impulse. The estimate is unaffected. (native
     * attribute: mAngularFrictionImpulse)
     *
     * @return the impulse value (in kilogram.meters per second)
     */
    @Override
    public float getAngularFrictionImpulse() {
        long estimateVa = va();
        float result = getAngularFrictionImpulse(estimateVa);

        return result;
    }

    /**
     * Copy the angular velocity of body 1. The estimate is unaffected. (native
     * attribute: mAngularVelocity1)
     *
     * @return a new velocity vector (in radians per second, in system
     * coordinates)
     */
    @Override
    public Vec3 getAngularVelocity1() {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getAngularVelocity1(estimateVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the angular velocity of body 1. The estimate is unaffected. (native
     * attribute: mAngularVelocity1)
     *
     * @param storeResult storage for the velocity (in radians per second, in
     * system coordinates, not {@code null}, modified)
     */
    @Override
    public void getAngularVelocity1(Vec3 storeResult) {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getAngularVelocity1(estimateVa, storeFloats);
        storeResult.set(storeFloats);
    }

    /**
     * Copy the angular velocity of body 2. The estimate is unaffected. (native
     * attribute: mAngularVelocity2)
     *
     * @return a new velocity vector (in radians per second, in system
     * coordinates)
     */
    @Override
    public Vec3 getAngularVelocity2() {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getAngularVelocity2(estimateVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the angular velocity of body 2. The estimate is unaffected. (native
     * attribute: mAngularVelocity2)
     *
     * @param storeResult storage for the velocity (in radians per second, in
     * system coordinates, not {@code null}, modified)
     */
    @Override
    public void getAngularVelocity2(Vec3 storeResult) {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getAngularVelocity2(estimateVa, storeFloats);
        storeResult.set(storeFloats);
    }

    /**
     * Return the impulse of the specified contact. The estimate is unaffected.
     * (native attribute: mContactImpulse)
     *
     * @param index which contact (&ge;0)
     * @return the impulse (in kilogram.meters per second)
     */
    @Override
    public float getContactImpulse(int index) {
        long estimateVa = va();
        float result = getContactImpulse(estimateVa, index);

        return result;
    }

    /**
     * Copy the impulses to an array. The estimate is unaffected. (native
     * attribute: mContactImpulse)
     *
     * @return a new array of impulses (in kilogram.meters per second)
     */
    @Override
    public float[] getContactImpulses() {
        long estimateVa = va();
        int numImpulses = countContactImpulses(estimateVa);
        float[] result = new float[numImpulses];
        for (int index = 0; index < numImpulses; ++index) {
            result[index] = getContactImpulse(estimateVa, index);
        }

        return result;
    }

    /**
     * Copy the (linear) friction impulse. The estimate is unaffected. (native
     * attribute: mFrictionImpulse)
     *
     * @return a new impulse vector (in kilogram.meters^2 per second, in system
     * coordinates)
     */
    @Override
    public Vec3 getFrictionImpulse() {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getFrictionImpulse(estimateVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the (linear) friction impulse. The estimate is unaffected. (native
     * attribute: mFrictionImpulse)
     *
     * @param storeResult storage for the impulse (in kilogram.meters^2 per
     * second, in system coordinates, not {@code null}, modified)
     */
    @Override
    public void getFrictionImpulse(Vec3 storeResult) {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getFrictionImpulse(estimateVa, storeFloats);
        storeResult.set(storeFloats);
    }

    /**
     * Copy the offset where friction is applied relative to the base offset of
     * the manifold. The estimate is unaffected. (native attribute:
     * mFrictionPoint)
     *
     * @return the offset (in meters)
     */
    @Override
    public Vec3 getFrictionPoint() {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getFrictionPoint(estimateVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the offset where friction is applied relative to the base offset of
     * the manifold. The estimate is unaffected. (native attribute:
     * mFrictionPoint)
     *
     * @param storeResult storage for the offset (in meters, not {@code null},
     * modified)
     */
    @Override
    public void getFrictionPoint(Vec3 storeResult) {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getFrictionPoint(estimateVa, storeFloats);
        storeResult.set(storeFloats);
    }

    /**
     * Copy the linear velocity of body 1. The estimate is unaffected. (native
     * attribute: mLinearVelocity1)
     *
     * @return a new velocity vector (in meters per second, in system
     * coordinates)
     */
    @Override
    public Vec3 getLinearVelocity1() {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getLinearVelocity1(estimateVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the linear velocity of body 1. The estimate is unaffected. (native
     * attribute: mLinearVelocity1)
     *
     * @param storeResult storage for the velocity (in meters per second, in
     * system coordinates, not {@code null}, modified)
     */
    @Override
    public void getLinearVelocity1(Vec3 storeResult) {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getLinearVelocity1(estimateVa, storeFloats);
        storeResult.set(storeFloats);
    }

    /**
     * Copy the linear velocity of body 2. The estimate is unaffected. (native
     * attribute: mLinearVelocity1)
     *
     * @return a new velocity vector (in meters per second, in system
     * coordinates)
     */
    @Override
    public Vec3 getLinearVelocity2() {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getLinearVelocity2(estimateVa, storeFloats);
        Vec3 result = new Vec3(storeFloats);

        return result;
    }

    /**
     * Copy the linear velocity of body 2. The estimate is unaffected. (native
     * attribute: mLinearVelocity2)
     *
     * @param storeResult storage for the velocity (in meters per second, in
     * system coordinates, not {@code null}, modified)
     */
    @Override
    public void getLinearVelocity2(Vec3 storeResult) {
        long estimateVa = va();
        FloatBuffer storeFloats = Temporaries.floatBuffer1.get();
        getLinearVelocity2(estimateVa, storeFloats);
        storeResult.set(storeFloats);
    }
    // *************************************************************************
    // native private methods

    native private static void appendContactImpulse(
            long estimateVa, float impulse);

    native private static void assign(long targetVa, long sourceVa);

    native private static void clearContactImpulses(long estimateVa);

    native private static int countContactImpulses(long estimateVa);

    native private static long createCopy(long originalVa);

    native private static long createDefault();

    native private static void free(long estimateVa);

    native private static float getAngularFrictionImpulse(long estimateVa);

    native private static void getAngularVelocity1(
            long estimateVa, FloatBuffer storeFloats);

    native private static void getAngularVelocity2(
            long estimateVa, FloatBuffer storeFloats);

    native private static float getContactImpulse(long estimateVa, int index);

    native private static void getFrictionImpulse(
            long estimateVa, FloatBuffer storeFloats);

    native private static void getFrictionPoint(
            long estimateVa, FloatBuffer storeFloats);

    native private static void getLinearVelocity1(
            long estimateVa, FloatBuffer storeFloats);

    native private static void getLinearVelocity2(
            long estimateVa, FloatBuffer storeFloats);

    native private static void setAngularFrictionImpulse(
            long estimateVa, float impulse);

    native private static void setAngularVelocity1(
            long estimateVa, float wx, float wy, float wz);

    native private static void setAngularVelocity2(
            long estimateVa, float wx, float wy, float wz);

    native private static void setContactImpulse(
            long estimateVa, int index, float impulse);

    native private static void setFrictionImpulse(
            long estimateVa, float ix, float iy, float iz);

    native private static void setFrictionPoint(
            long estimateVa, float dx, float dy, float dz);

    native private static void setLinearVelocity1(
            long estimateVa, float vx, float vy, float vz);

    native private static void setLinearVelocity2(
            long estimateVa, float vx, float vy, float vz);
}
