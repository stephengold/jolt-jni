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

/*
 * Author: Stephen Gold
 */
#include "Jolt/Jolt.h"
#include "Jolt/Physics/Collision/ContactListener.h"
#include "auto/com_github_stephengold_joltjni_SolvedContactManifold.h"
#include "glue/glue.h"

using namespace JPH;

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    assign
 * Signature: (JJ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_assign
  BODYOF_ASSIGN(SolvedContactManifold)

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    countRelativeContactPoints
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_countRelativeContactPoints
  (JNIEnv *, jclass, jlong manifoldVa) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const SolvedContactPoints::size_type result
            = pManifold->mRelativeContactPoints.size();
    return result;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    createCopy
 * Signature: (J)J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_createCopy
  BODYOF_CREATE_COPY(SolvedContactManifold)

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    createDefault
 * Signature: ()J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_createDefault
  BODYOF_CREATE_DEFAULT(SolvedContactManifold)

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    free
 * Signature: (J)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_free
  BODYOF_FREE(SolvedContactManifold)

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getAngularFrictionImpulse
 * Signature: (J)F
 */
JNIEXPORT jfloat JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getAngularFrictionImpulse
  (JNIEnv *, jclass, jlong manifoldVa) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const float result = pManifold->mAngularFrictionImpulse;
    return result;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getAngularImpulse1
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getAngularImpulse1
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jobject storeFloats) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pManifold->mAngularImpulse1;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getAngularImpulse2
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getAngularImpulse2
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jobject storeFloats) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pManifold->mAngularImpulse2;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getFrictionImpulse
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getFrictionImpulse
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jobject storeFloats) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pManifold->mFrictionImpulse;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getFrictionPoint
 * Signature: (JLjava/nio/DoubleBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getFrictionPoint
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jobject storeDoubles) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    DIRECT_DOUBLE_BUFFER(pEnv, storeDoubles, pDoubles, capacityDoubles);
    JPH_ASSERT(capacityDoubles >= 3);
    const RVec3& result = pManifold->mFrictionPoint;
    pDoubles[0] = result.GetX();
    pDoubles[1] = result.GetY();
    pDoubles[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getLinearImpulse
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getLinearImpulse
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jobject storeFloats) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pManifold->mLinearImpulse;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getRelativeContactPoint
 * Signature: (JILjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getRelativeContactPoint
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jint index, jobject storeFloats) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 4);
    const Vec4& result = pManifold->mRelativeContactPoints[index];
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
    pFloats[3] = result.GetW();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getSubShapeId1
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getSubShapeId1
  (JNIEnv *, jclass, jlong manifoldVa) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const SubShapeID& result = pManifold->mSubShapeID1;
    return result.GetValue();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getSubShapeId2
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getSubShapeId2
  (JNIEnv *, jclass, jlong manifoldVa) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const SubShapeID& result = pManifold->mSubShapeID2;
    return result.GetValue();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    getWorldSpaceNormal
 * Signature: (JLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_getWorldSpaceNormal
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jobject storeFloats) {
    const SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3& result = pManifold->mWorldSpaceNormal;
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setAngularFrictionImpulse
 * Signature: (JF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setAngularFrictionImpulse
  (JNIEnv *, jclass, jlong manifoldVa, jfloat impulse) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    pManifold->mAngularFrictionImpulse = impulse;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setAngularImpulse1
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setAngularImpulse1
  (JNIEnv *, jclass, jlong manifoldVa, jfloat jx, jfloat jy, jfloat jz) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const Vec3 impulse(jx, jy, jz);
    pManifold->mAngularImpulse1 = impulse;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setAngularImpulse2
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setAngularImpulse2
  (JNIEnv *, jclass, jlong manifoldVa, jfloat jx, jfloat jy, jfloat jz) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const Vec3 impulse(jx, jy, jz);
    pManifold->mAngularImpulse2 = impulse;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setFrictionImpulse
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setFrictionImpulse
  (JNIEnv *, jclass, jlong manifoldVa, jfloat ix, jfloat iy, jfloat iz) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const Vec3 impulse(ix, iy, iz);
    pManifold->mFrictionImpulse = impulse;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setFrictionPoint
 * Signature: (JDDD)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setFrictionPoint
  (JNIEnv *, jclass, jlong manifoldVa, jdouble xx, jdouble yy, jdouble zz) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const RVec3 location(xx, yy, zz);
    pManifold->mFrictionPoint = location;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setLinearImpulse
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setLinearImpulse
  (JNIEnv *, jclass, jlong manifoldVa, jfloat ix, jfloat iy, jfloat iz) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const Vec3 impulse(ix, iy, iz);
    pManifold->mLinearImpulse = impulse;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setSubShapeId1
 * Signature: (JI)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setSubShapeId1
  (JNIEnv *, jclass, jlong manifoldVa, jint subShapeId) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    SubShapeID id;
    id.SetValue(subShapeId);
    pManifold->mSubShapeID1 = id;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setSubShapeId2
 * Signature: (JI)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setSubShapeId2
  (JNIEnv *, jclass, jlong manifoldVa, jint subShapeId) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    SubShapeID id;
    id.SetValue(subShapeId);
    pManifold->mSubShapeID2 = id;
}

/*
 * Class:     com_github_stephengold_joltjni_SolvedContactManifold
 * Method:    setWorldSpaceNormal
 * Signature: (JFFF)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SolvedContactManifold_setWorldSpaceNormal
  (JNIEnv *, jclass, jlong manifoldVa, jfloat nx, jfloat ny, jfloat nz) {
    SolvedContactManifold * const pManifold
            = reinterpret_cast<SolvedContactManifold *> (manifoldVa);
    const Vec3 normal(nx, ny, nz);
    pManifold->mWorldSpaceNormal = normal;
}