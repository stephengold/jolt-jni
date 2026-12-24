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
#include "Jolt/Physics/SoftBody/SoftBodyManifold.h"
#include "auto/com_github_stephengold_joltjni_SoftBodyManifold.h"
#include "glue/glue.h"

using namespace JPH;

/*
 * Class:     com_github_stephengold_joltjni_SoftBodyManifold
 * Method:    countVertices
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SoftBodyManifold_countVertices
  (JNIEnv *, jclass, jlong manifoldVa) {
    const SoftBodyManifold * const pManifold
            = reinterpret_cast<SoftBodyManifold *> (manifoldVa);
    const Array<SoftBodyVertex>& vertices = pManifold->GetVertices();
    const Array<SoftBodyVertex>::size_type result = vertices.size();
    return result;
}

/*
 * Class:     com_github_stephengold_joltjni_SoftBodyManifold
 * Method:    getContactBodyId
 * Signature: (JJ)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SoftBodyManifold_getContactBodyId
  (JNIEnv *, jclass, jlong manifoldVa, jlong vertexVa) {
    const SoftBodyManifold * const pManifold
            = reinterpret_cast<SoftBodyManifold *> (manifoldVa);
    const SoftBodyVertex * const pVertex
            = reinterpret_cast<SoftBodyVertex *> (vertexVa);
    const BodyID result = pManifold->GetContactBodyID(*pVertex);
    return result.GetIndexAndSequenceNumber();
}

/*
 * Class:     com_github_stephengold_joltjni_SoftBodyManifold
 * Method:    getContactNormal
 * Signature: (JJLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SoftBodyManifold_getContactNormal
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jlong vertexVa, jobject storeFloats) {
    const SoftBodyManifold * const pManifold
            = reinterpret_cast<SoftBodyManifold *> (manifoldVa);
    const SoftBodyVertex * const pVertex
            = reinterpret_cast<SoftBodyVertex *> (vertexVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3 result = pManifold->GetContactNormal(*pVertex);
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_SoftBodyManifold
 * Method:    getLocalContactPoint
 * Signature: (JJLjava/nio/FloatBuffer;)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SoftBodyManifold_getLocalContactPoint
  (JNIEnv *pEnv, jclass, jlong manifoldVa, jlong vertexVa, jobject storeFloats) {
    const SoftBodyManifold * const pManifold
            = reinterpret_cast<SoftBodyManifold *> (manifoldVa);
    const SoftBodyVertex * const pVertex
            = reinterpret_cast<SoftBodyVertex *> (vertexVa);
    DIRECT_FLOAT_BUFFER(pEnv, storeFloats, pFloats, capacityFloats);
    JPH_ASSERT(capacityFloats >= 3);
    const Vec3 result = pManifold->GetLocalContactPoint(*pVertex);
    pFloats[0] = result.GetX();
    pFloats[1] = result.GetY();
    pFloats[2] = result.GetZ();
}

/*
 * Class:     com_github_stephengold_joltjni_SoftBodyManifold
 * Method:    getNumSensorContacts
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SoftBodyManifold_getNumSensorContacts
  (JNIEnv *, jclass, jlong manifoldVa) {
    const SoftBodyManifold * const pManifold
            = reinterpret_cast<SoftBodyManifold *> (manifoldVa);
    const uint result = pManifold->GetNumSensorContacts();
    return result;
}

/*
 * Class:     com_github_stephengold_joltjni_SoftBodyManifold
 * Method:    getSensorContactBodyId
 * Signature: (JI)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SoftBodyManifold_getSensorContactBodyId
  (JNIEnv *, jclass, jlong manifoldVa, jint index) {
    const SoftBodyManifold * const pManifold
            = reinterpret_cast<SoftBodyManifold *> (manifoldVa);
    const BodyID result = pManifold->GetSensorContactBodyID(index);
    return result.GetIndexAndSequenceNumber();
}

/*
 * Class:     com_github_stephengold_joltjni_SoftBodyManifold
 * Method:    getVertex
 * Signature: (JI)J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_SoftBodyManifold_getVertex
  (JNIEnv *, jclass, jlong manifoldVa, jint index) {
    const SoftBodyManifold * const pManifold
            = reinterpret_cast<SoftBodyManifold *> (manifoldVa);
    const Array<SoftBodyVertex>& vertices = pManifold->GetVertices();
    const SoftBodyVertex * const pResult = &vertices.at(index);
    return reinterpret_cast<jlong> (pResult);
}

/*
 * Class:     com_github_stephengold_joltjni_SoftBodyManifold
 * Method:    hasContact
 * Signature: (JJ)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_SoftBodyManifold_hasContact
  (JNIEnv *, jclass, jlong manifoldVa, jlong vertexVa) {
    const SoftBodyManifold * const pManifold
            = reinterpret_cast<SoftBodyManifold *> (manifoldVa);
    const SoftBodyVertex * const pVertex
            = reinterpret_cast<SoftBodyVertex *> (vertexVa);
    const bool result = pManifold->HasContact(*pVertex);
    return result;
}