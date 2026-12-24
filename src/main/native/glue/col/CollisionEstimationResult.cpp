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

/*
 * Author: Stephen Gold
 */
#include "Jolt/Jolt.h"
#include "Jolt/Physics/Collision/EstimateCollisionResponse.h"
#include "auto/com_github_stephengold_joltjni_CollisionEstimationResult.h"
#include "glue/glue.h"

using namespace JPH;

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    appendContactImpulse
 * Signature: (JF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_appendContactImpulse
  (JNIEnv *, jclass, jlong estimateVa, jfloat impulse) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    pEstimate->mContactImpulse.push_back(impulse);
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    assign
 * Signature: (JJ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_assign
  BODYOF_ASSIGN(CollisionEstimationResult)

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    clearContactImpulses
 * Signature: (J)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_clearContactImpulses
  (JNIEnv *, jclass, jlong estimateVa) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    pEstimate->mContactImpulse.clear();
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    countContactImpulses
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_countContactImpulses
  (JNIEnv *, jclass, jlong estimateVa) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const uint result = pEstimate->mContactImpulse.size();
    return result;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    createCopy
 * Signature: (J)J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_createCopy
  BODYOF_CREATE_COPY(CollisionEstimationResult)

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    createDefault
 * Signature: ()J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_createDefault
  BODYOF_CREATE_DEFAULT(CollisionEstimationResult)

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    free
 * Signature: (J)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_free
  BODYOF_FREE(CollisionEstimationResult)

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    getAngularFrictionImpulse
 * Signature: (J)F
 */
JNIEXPORT jfloat JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_getAngularFrictionImpulse
  (JNIEnv *, jclass, jlong estimateVa) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const float result = pEstimate->mAngularFrictionImpulse;
    return result;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    getAngularVelocity1
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_getAngularVelocity1
  (JNIEnv *pEnv, jclass, jlong estimateVa, jobject storeFloats) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pEstimate->mAngularVelocity1;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    getAngularVelocity2
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_getAngularVelocity2
  (JNIEnv *pEnv, jclass, jlong estimateVa, jobject storeFloats) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pEstimate->mAngularVelocity2;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    getContactImpulse
 * Signature: (JI)F
 */
JNIEXPORT jfloat JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_getContactImpulse
  (JNIEnv *, jclass, jlong estimateVa, jint index) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const float result = pEstimate->mContactImpulse[index];
    return result;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    getFrictionImpulse
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_getFrictionImpulse
  (JNIEnv *pEnv, jclass, jlong estimateVa, jobject storeFloats) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pEstimate->mFrictionImpulse;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    getFrictionPoint
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_getFrictionPoint
  (JNIEnv *pEnv, jclass, jlong estimateVa, jobject storeFloats) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pEstimate->mFrictionPoint;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    getLinearVelocity1
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_getLinearVelocity1
  (JNIEnv *pEnv, jclass, jlong estimateVa, jobject storeFloats) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pEstimate->mLinearVelocity1;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    getLinearVelocity2
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_getLinearVelocity2
  (JNIEnv *pEnv, jclass, jlong estimateVa, jobject storeFloats) {
    const CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pEstimate->mLinearVelocity2;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    setAngularFrictionImpulse
 * Signature: (JF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_setAngularFrictionImpulse
  (JNIEnv *, jclass, jlong estimateVa, jfloat impulse) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    pEstimate->mAngularFrictionImpulse = impulse;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    setAngularVelocity1
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_setAngularVelocity1
  (JNIEnv *, jclass, jlong estimateVa, jfloat wx, jfloat wy, jfloat wz) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const Vec3 omega(wx, wy, wz);
    pEstimate->mAngularVelocity1 = omega;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    setAngularVelocity2
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_setAngularVelocity2
  (JNIEnv *, jclass, jlong estimateVa, jfloat wx, jfloat wy, jfloat wz) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const Vec3 omega(wx, wy, wz);
    pEstimate->mAngularVelocity2 = omega;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    setContactImpulse
 * Signature: (JIF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_setContactImpulse
  (JNIEnv *, jclass, jlong estimateVa, jint index, jfloat impulse) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    pEstimate->mContactImpulse[index] = impulse;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    setFrictionImpulse
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_setFrictionImpulse
  (JNIEnv *, jclass, jlong estimateVa, jfloat ix, jfloat iy, jfloat iz) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const Vec3 impulse(ix, iy, iz);
    pEstimate->mFrictionImpulse = impulse;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    setFrictionPoint
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_setFrictionPoint
  (JNIEnv *, jclass, jlong estimateVa, jfloat dx, jfloat dy, jfloat dz) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const Vec3 offset(dx, dy, dz);
    pEstimate->mFrictionPoint = offset;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    setLinearVelocity1
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_setLinearVelocity1
  (JNIEnv *, jclass, jlong estimateVa, jfloat vx, jfloat vy, jfloat vz) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const Vec3 velocity(vx, vy, vz);
    pEstimate->mLinearVelocity1 = velocity;
}

/*
 * Class:     com_github_stephengold_joltjni_CollisionEstimationResult
 * Method:    setLinearVelocity2
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_CollisionEstimationResult_setLinearVelocity2
  (JNIEnv *, jclass, jlong estimateVa, jfloat vx, jfloat vy, jfloat vz) {
    CollisionEstimationResult * const pEstimate
            = reinterpret_cast<CollisionEstimationResult *> (estimateVa);
    const Vec3 velocity(vx, vy, vz);
    pEstimate->mLinearVelocity2 = velocity;
}