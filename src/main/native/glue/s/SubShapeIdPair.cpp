/*
Copyright (c) 2024-2026 Stephen Gold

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
#include "Jolt/Physics/Collision/Shape/SubShapeIDPair.h"
#include "auto/com_github_stephengold_joltjni_SubShapeIdPair.h"
#include "glue/glue.h"

using namespace JPH;

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    assign
 * Signature: (JJ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_assign
  BODYOF_ASSIGN(SubShapeIDPair)

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    create
 * Signature: (IIII)J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_create
  (JNIEnv *, jclass, jint body1Id, jint subShapeId1, jint body2Id,
  jint subShapeId2) {
    const BodyID bid1(body1Id);
    SubShapeID ssid1;
    ssid1.SetValue(subShapeId1);
    const BodyID bid2(body2Id);
    SubShapeID ssid2;
    ssid1.SetValue(subShapeId2);
    SubShapeIDPair * const pResult
            = new SubShapeIDPair(bid1, ssid1, bid2, ssid2);
    TRACE_NEW("SubShapeIDPair", pResult)
    return reinterpret_cast<jlong> (pResult);
}

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    createCopy
 * Signature: (J)J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_createCopy
  BODYOF_CREATE_COPY(SubShapeIDPair)

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    createDefault
 * Signature: ()J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_createDefault
  BODYOF_CREATE_DEFAULT(SubShapeIDPair)

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    free
 * Signature: (J)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_free
  BODYOF_FREE(SubShapeIDPair)

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    getBody1Id
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_getBody1Id
  (JNIEnv *, jclass, jlong pairVa) {
    const SubShapeIDPair * const pPair
            = reinterpret_cast<SubShapeIDPair *> (pairVa);
    const BodyID result = pPair->GetBody1ID();
    return result.GetIndexAndSequenceNumber();
}

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    getBody2Id
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_getBody2Id
  (JNIEnv *, jclass, jlong pairVa) {
    const SubShapeIDPair * const pPair
            = reinterpret_cast<SubShapeIDPair *> (pairVa);
    const BodyID result = pPair->GetBody2ID();
    return result.GetIndexAndSequenceNumber();
}

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    getHash
 * Signature: (J)J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_getHash
  (JNIEnv *, jclass, jlong pairVa) {
    const SubShapeIDPair * const pPair
            = reinterpret_cast<SubShapeIDPair *> (pairVa);
    const uint64 result = pPair->GetHash();
    return result;
}

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    getSubShapeId1
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_getSubShapeId1
  (JNIEnv *, jclass, jlong pairVa) {
    const SubShapeIDPair * const pPair
            = reinterpret_cast<SubShapeIDPair *> (pairVa);
    const SubShapeID result = pPair->GetSubShapeID1();
    return result.GetValue();
}

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    getSubShapeId2
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_getSubShapeId2
  (JNIEnv *, jclass, jlong pairVa) {
    const SubShapeIDPair * const pPair
            = reinterpret_cast<SubShapeIDPair *> (pairVa);
    const SubShapeID result = pPair->GetSubShapeID2();
    return result.GetValue();
}

/*
 * Class:     com_github_stephengold_joltjni_SubShapeIdPair
 * Method:    isEqual
 * Signature: (JJ)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_SubShapeIdPair_isEqual
  BODYOF_IS_EQUAL(SubShapeIDPair)