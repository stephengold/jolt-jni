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
#include "Jolt/Physics/Body/BodyManager.h"
#include "auto/com_github_stephengold_joltjni_BodyManagerDrawSettings.h"
#include "glue/glue.h"

using namespace JPH;

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    assign
 * Signature: (JJ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_assign
  (JNIEnv *, jclass, jlong targetVa, jlong sourceVa) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pTarget
            = reinterpret_cast<BodyManager::DrawSettings *> (targetVa);
    const BodyManager::DrawSettings * const pSource
            = reinterpret_cast<BodyManager::DrawSettings *> (sourceVa);
    *pTarget = *pSource;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    createCopy
 * Signature: (J)J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_createCopy
  (JNIEnv *, jclass, jlong originalVa) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pOriginal
            = reinterpret_cast<BodyManager::DrawSettings *> (originalVa);
    BodyManager::DrawSettings * const pCopy
            = new BodyManager::DrawSettings(*pOriginal);
    TRACE_NEW("BodyManager::DrawSettings", pCopy)
    return reinterpret_cast<jlong> (pCopy);
#else
    return 0;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    createDefault
 * Signature: ()J
 */
JNIEXPORT jlong JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_createDefault
  (JNIEnv *, jclass) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pResult = new BodyManager::DrawSettings();
    TRACE_NEW("BodyManager::DrawSettings", pResult)
    return reinterpret_cast<jlong> (pResult);
#else
    return 0;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    free
 * Signature: (J)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_free
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    TRACE_DELETE("BodyManager::DrawSettings", pSettings)
    delete pSettings;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawBoundingBox
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawBoundingBox
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawBoundingBox;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawCenterOfMassTransform
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawCenterOfMassTransform
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawCenterOfMassTransform;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawGetSupportFunction
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawGetSupportFunction
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawGetSupportFunction;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawGetSupportingFace
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawGetSupportingFace
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawGetSupportingFace;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawMassAndInertia
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawMassAndInertia
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawMassAndInertia;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawShape
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawShape
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawShape;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawShapeColor
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawShapeColor
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jint result = (jint) pSettings->mDrawShapeColor;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawShapeWireframe
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawShapeWireframe
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawShapeWireframe;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSleepStats
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSleepStats
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSleepStats;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyBendConstraints
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyBendConstraints
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyBendConstraints;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyConstraintColor
 * Signature: (J)I
 */
JNIEXPORT jint JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyConstraintColor
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jint result = (jint) pSettings->mDrawSoftBodyConstraintColor;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyEdgeConstraints
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyEdgeConstraints
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyEdgeConstraints;
    return result;
#else
    return JNI_FALSE;
#endif
}
/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyLraConstraints
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyLraConstraints
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyLRAConstraints;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyPredictedBounds
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyPredictedBounds
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyPredictedBounds;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyRodBendTwistConstraints
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyRodBendTwistConstraints
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyRodBendTwistConstraints;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyRods
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyRods
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyRods;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyRodStates
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyRodStates
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyRodStates;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodySkinConstraints
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodySkinConstraints
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodySkinConstraints;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyVertexVelocities
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyVertexVelocities
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyVertexVelocities;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyVertices
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyVertices
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyVertices;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSoftBodyVolumeConstraints
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSoftBodyVolumeConstraints
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSoftBodyVolumeConstraints;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawSupportDirection
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawSupportDirection
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawSupportDirection;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawVelocity
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawVelocity
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawVelocity;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    getDrawWorldTransform
 * Signature: (J)Z
 */
JNIEXPORT jboolean JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_getDrawWorldTransform
  (JNIEnv *, jclass, jlong settingsVa) {
#ifdef JPH_DEBUG_RENDERER
    const BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const jboolean result = pSettings->mDrawWorldTransform;
    return result;
#else
    return JNI_FALSE;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawBoundingBox
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawBoundingBox
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawBoundingBox = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawCenterOfMassTransform
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawCenterOfMassTransform
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawCenterOfMassTransform = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawGetSupportFunction
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawGetSupportFunction
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawGetSupportFunction = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawGetSupportingFace
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawGetSupportingFace
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawGetSupportingFace = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawMassAndInertia
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawMassAndInertia
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawMassAndInertia = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawShape
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawShape
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawShape = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawShapeColor
 * Signature: (JI)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawShapeColor
  (JNIEnv *, jclass, jlong settingsVa, jint ordinal) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const BodyManager::EShapeColor coloring
            = (BodyManager::EShapeColor) ordinal;
    pSettings->mDrawShapeColor = coloring;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawShapeWireframe
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawShapeWireframe
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawShapeWireframe = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSleepStats
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSleepStats
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSleepStats = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyBendConstraints
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyBendConstraints
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyBendConstraints = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyConstraintColor
 * Signature: (JI)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyConstraintColor
  (JNIEnv *, jclass, jlong settingsVa, jint ordinal) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    const ESoftBodyConstraintColor coloring
            = (ESoftBodyConstraintColor) ordinal;
    pSettings->mDrawSoftBodyConstraintColor = coloring;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyEdgeConstraints
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyEdgeConstraints
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyEdgeConstraints = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyLraConstraints
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyLraConstraints
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyLRAConstraints = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyPredictedBounds
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyPredictedBounds
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyPredictedBounds = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyRodBendTwistConstraints
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyRodBendTwistConstraints
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyRodBendTwistConstraints = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyRods
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyRods
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyRods = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyRodStates
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyRodStates
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyRodStates = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodySkinConstraints
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodySkinConstraints
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodySkinConstraints = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyVertexVelocities
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyVertexVelocities
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyVertexVelocities = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyVertices
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyVertices
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyVertices = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSoftBodyVolumeConstraints
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSoftBodyVolumeConstraints
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSoftBodyVolumeConstraints = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawSupportDirection
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawSupportDirection
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawSupportDirection = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawVelocity
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawVelocity
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawVelocity = draw;
#endif
}

/*
 * Class:     com_github_stephengold_joltjni_BodyManagerDrawSettings
 * Method:    setDrawWorldTransform
 * Signature: (JZ)V
 */
JNIEXPORT void JNICALL Java_com_github_stephengold_joltjni_BodyManagerDrawSettings_setDrawWorldTransform
  (JNIEnv *, jclass, jlong settingsVa, jboolean draw) {
#ifdef JPH_DEBUG_RENDERER
    BodyManager::DrawSettings * const pSettings
            = reinterpret_cast<BodyManager::DrawSettings *> (settingsVa);
    pSettings->mDrawWorldTransform = draw;
#endif
}