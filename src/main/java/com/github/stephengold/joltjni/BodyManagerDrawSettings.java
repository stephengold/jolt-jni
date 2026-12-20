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
package com.github.stephengold.joltjni;

import com.github.stephengold.joltjni.enumerate.EShapeColor;
import com.github.stephengold.joltjni.enumerate.ESoftBodyConstraintColor;
import com.github.stephengold.joltjni.readonly.ConstBodyManagerDrawSettings;

/**
 * Render settings for debug visualization. (native type:
 * {@code BodyManager::DrawSettings})
 *
 * @author Stephen Gold sgold@sonic.net
 */
public class BodyManagerDrawSettings
        extends JoltPhysicsObject
        implements ConstBodyManagerDrawSettings {
    // *************************************************************************
    // constructors

    /**
     * Instantiate settings with the default values.
     */
    public BodyManagerDrawSettings() {
        long settingsVa = createDefault();
        setVirtualAddress(settingsVa, () -> free(settingsVa));
    }

    /**
     * Instantiate a copy of the specified settings.
     *
     * @param original the settings to copy (not {@code null}, unaffected)
     */
    public BodyManagerDrawSettings(ConstBodyManagerDrawSettings original) {
        long originalVa = original.targetVa();
        long copyVa = createCopy(originalVa);
        setVirtualAddress(copyVa, () -> free(copyVa));
    }
    // *************************************************************************
    // new methods exposed

    /**
     * Copy the argument to the current settings.
     *
     * @param source the settings to copy (not {@code null}, unaffected)
     */
    public void set(ConstBodyManagerDrawSettings source) {
        long targetVa = va();
        long sourceVa = source.targetVa();
        assign(targetVa, sourceVa);
    }

    /**
     * Alter whether to visualize the bounding box of each body. (native
     * attribute: mDrawBoundingBox)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false}
     */
    public void setDrawBoundingBox(boolean draw) {
        long settingsVa = va();
        setDrawBoundingBox(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the center of mass of each body. (native
     * attribute: mDrawCenterOfMassTransform)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawCenterOfMassTransform(boolean draw) {
        long settingsVa = va();
        setDrawCenterOfMassTransform(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the {@code GetSupport()} function.(native
     * attribute: mDrawGetSupportFunction)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawGetSupportFunction(boolean draw) {
        long settingsVa = va();
        setDrawGetSupportFunction(settingsVa, draw);
    }

    /**
     * Alter whether to visualize faces that were found to be colliding. (native
     * attribute: mDrawGetSupportingFace)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawGetSupportingFace(boolean draw) {
        long settingsVa = va();
        setDrawGetSupportingFace(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the inertia of each body as its box
     * equivalent. (native attribute: mDrawMassAndInertia)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawMassAndInertia(boolean draw) {
        long settingsVa = va();
        setDrawMassAndInertia(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the shape of each body. (native attribute:
     * mDrawShape)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=true)
     */
    public void setDrawShape(boolean draw) {
        long settingsVa = va();
        setDrawShape(settingsVa, draw);
    }

    /**
     * Alter the coloring scheme for shapes. (native attribute: mDrawShapeColor)
     *
     * @param color the desired coloring scheme (not {@code null},
     * default=MotionTypeColor)
     */
    public void setDrawShapeColor(EShapeColor color) {
        long settingsVa = va();
        int ordinal = color.ordinal();
        setDrawShapeColor(settingsVa, ordinal);
    }

    /**
     * Alter whether to draw wireframes when {@code mDrawShapes} is
     * {@code true}. (native attribute: mDrawShapeWireframe)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawShapeWireframe(boolean draw) {
        long settingsVa = va();
        setDrawShapeWireframe(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the sleep-algorithm state of each body.
     * (native attribute: mDrawSleepStats)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSleepStats(boolean draw) {
        long settingsVa = va();
        setDrawSleepStats(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the bend constraints of each soft body.
     * (native attribute: mDrawSoftBodyBendConstraints)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyBendConstraints(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyBendConstraints(settingsVa, draw);
    }

    /**
     * Alter the coloring scheme for soft-body constraints. (native attribute:
     * mDrawSoftBodyConstraintColor)
     *
     * @param color the desired coloring scheme {@code null},
     * default=ConstraintType)
     */
    public void setDrawSoftBodyConstraintColor(ESoftBodyConstraintColor color) {
        long settingsVa = va();
        int ordinal = color.ordinal();
        setDrawSoftBodyConstraintColor(settingsVa, ordinal);
    }

    /**
     * Alter whether to visualize the edge constraints of each soft body.
     * (native attribute: mDrawSoftBodyEdgeConstraints)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyEdgeConstraints(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyEdgeConstraints(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the LRA constraints of each soft body.(native
     * attribute: mDrawSoftBodyLRAConstraints)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyLraConstraints(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyLraConstraints(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the predicted bounds of each soft body.
     * (native attribute: mDrawSoftBodyPredictedBounds)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyPredictedBounds(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyPredictedBounds(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the rod bend/twist constraints of each soft
     * body. (native attribute: mDrawSoftBodyRodBendTwistConstraints)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyRodBendTwistConstraints(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyRodBendTwistConstraints(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the rods of each soft body. (native attribute:
     * mDrawSoftBodyRods)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyRods(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyRods(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the rod orientations and angular velocities of
     * each soft body. (native attribute: mDrawSoftBodyRodStates)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyRodStates(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyRodStates(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the skin constraints of each soft body.
     * (native attribute: mDrawSoftBodySkinConstraints)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodySkinConstraints(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodySkinConstraints(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the velocities of the vertices of each soft
     * body. (native attribute: mDrawSoftBodyVertexVelocities)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyVertexVelocities(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyVertexVelocities(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the vertices of each soft body. (native
     * attribute: mDrawSoftBodyVertices)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyVertices(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyVertices(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the volume constraints of each soft body.
     * (native attribute: mDrawSoftBodyVolumeConstraints)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSoftBodyVolumeConstraints(boolean draw) {
        long settingsVa = va();
        setDrawSoftBodyVolumeConstraints(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the direction mapped to a specific point when
     * {@code mDrawGetSupportFunction} is {@code true}. (native attribute:
     * mDrawSupportDirection)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawSupportDirection(boolean draw) {
        long settingsVa = va();
        setDrawSupportDirection(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the velocity vector of each body. (native
     * attribute: mDrawVelocity)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawVelocity(boolean draw) {
        long settingsVa = va();
        setDrawVelocity(settingsVa, draw);
    }

    /**
     * Alter whether to visualize the world transform of each body. (native
     * attribute: mDrawWorldTransform)
     *
     * @param draw {@code true} to visualize, {@code false} means don't
     * visualize (default=false)
     */
    public void setDrawWorldTransform(boolean draw) {
        long settingsVa = va();
        setDrawWorldTransform(settingsVa, draw);
    }
    // *************************************************************************
    // ConstBodyManagerDrawSettings methods

    /**
     * Test whether to visualize the bounding box of each body. The settings are
     * unaffected. (native attribute: mDrawBoundingBox)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawBoundingBox() {
        long settingsVa = va();
        boolean result = getDrawBoundingBox(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the center of mass of each body. The settings
     * are unaffected. (native attribute: mDrawCenterOfMassTransform)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawCenterOfMassTransform() {
        long settingsVa = va();
        boolean result = getDrawCenterOfMassTransform(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the {@code GetSupport()} function. The settings
     * are unaffected. (native attribute: mDrawGetSupportFunction)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawGetSupportFunction() {
        long settingsVa = va();
        boolean result = getDrawGetSupportFunction(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize faces that were found to be colliding. The
     * settings are unaffected. (native attribute: mDrawGetSupportingFace)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawGetSupportingFace() {
        long settingsVa = va();
        boolean result = getDrawGetSupportingFace(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the inertia of each body as its box equivalent.
     * The settings are unaffected. (native attribute: mDrawMassAndInertia)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawMassAndInertia() {
        long settingsVa = va();
        boolean result = getDrawMassAndInertia(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the shape of each body. The settings are
     * unaffected. (native attribute: mDrawShape)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawShape() {
        long settingsVa = va();
        boolean result = getDrawShape(settingsVa);

        return result;
    }

    /**
     * Return the coloring scheme for shapes. The settings are unaffected.
     * (native attribute: mDrawShapeColor)
     *
     * @return an enum value (not {@code null})
     */
    @Override
    public EShapeColor getDrawShapeColor() {
        long settingsVa = va();
        int ordinal = getDrawShapeColor(settingsVa);
        EShapeColor result = EShapeColor.values()[ordinal];

        return result;
    }

    /**
     * Test whether to draw wireframes when {@code mDrawShapes} is {@code true}.
     * The settings are unaffected. (native attribute: mDrawShapeWireframe)
     *
     * @return {@code true} if wireframe, otherwise {@code false}
     */
    @Override
    public boolean getDrawShapeWireframe() {
        long settingsVa = va();
        boolean result = getDrawShapeWireframe(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the sleep-algorithm state of each body. The
     * settings are unaffected. (native attribute: mDrawSleepStats)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSleepStats() {
        long settingsVa = va();
        boolean result = getDrawSleepStats(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the bend constraints of each soft body. The
     * settings are unaffected. (native attribute: mDrawSoftBodyBendConstraints)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyBendConstraints() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyBendConstraints(settingsVa);

        return result;
    }

    /**
     * Return the coloring scheme for soft-body constraints. The settings are
     * unaffected. (native attribute: mDrawSoftBodyConstraintColor)
     *
     * @return an enum value (not {@code null})
     */
    @Override
    public ESoftBodyConstraintColor getDrawSoftBodyConstraintColor() {
        long settingsVa = va();
        int ordinal = getDrawSoftBodyConstraintColor(settingsVa);
        ESoftBodyConstraintColor result
                = ESoftBodyConstraintColor.values()[ordinal];

        return result;
    }

    /**
     * Test whether to visualize the edge constraints of each soft body. The
     * settings are unaffected. (native attribute: mDrawSoftBodyEdgeConstraints)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyEdgeConstraints() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyEdgeConstraints(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the LRA constraints of each soft body. The
     * settings are unaffected. (native attribute: mDrawSoftBodyLRAConstraints)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyLraConstraints() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyLraConstraints(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the predicted bounds of each soft body. The
     * settings are unaffected. (native attribute: mDrawSoftBodyPredictedBounds)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyPredictedBounds() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyPredictedBounds(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the rod bend/twist constraints of each soft
     * body. The settings are unaffected. (native attribute:
     * mDrawSoftBodyRodBendTwistConstraints)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyRodBendTwistConstraints() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyRodBendTwistConstraints(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the rods of each soft body. The settings are
     * unaffected. (native attribute: mDrawSoftBodyRods)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyRods() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyRods(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the rod orientations and angular velocities of
     * each soft body. The settings are unaffected. (native attribute:
     * mDrawSoftBodyRodStates)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyRodStates() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyRodStates(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the skin constraints of each soft body. The
     * settings are unaffected. (native attribute: mDrawSoftBodySkinConstraints)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodySkinConstraints() {
        long settingsVa = va();
        boolean result = getDrawSoftBodySkinConstraints(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the velocities of the vertices of each soft
     * body. The settings are unaffected. (native attribute:
     * mDrawSoftBodyVertexVelocities)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyVertexVelocities() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyVertexVelocities(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the vertices of each soft body. The settings
     * are unaffected. (native attribute: mDrawSoftBodyVertices)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyVertices() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyVertices(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the volume constraints of each soft body. The
     * settings are unaffected. (native attribute:
     * mDrawSoftBodyVolumeConstraints)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSoftBodyVolumeConstraints() {
        long settingsVa = va();
        boolean result = getDrawSoftBodyVolumeConstraints(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the direction mapped to a specific point when
     * {@code mDrawGetSupportFunction} is {@code true}. The settings are
     * unaffected. (native attribute: mDrawSupportDirection)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawSupportDirection() {
        long settingsVa = va();
        boolean result = getDrawSupportDirection(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the velocity vector of each body. The settings
     * are unaffected. (native attribute: mDrawVelocity)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawVelocity() {
        long settingsVa = va();
        boolean result = getDrawVelocity(settingsVa);

        return result;
    }

    /**
     * Test whether to visualize the world transform of each body. The settings
     * are unaffected. (native attribute: mDrawWorldTransform)
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    @Override
    public boolean getDrawWorldTransform() {
        long settingsVa = va();
        boolean result = getDrawWorldTransform(settingsVa);

        return result;
    }
    // *************************************************************************
    // native private methods

    native private static void assign(long targetVa, long sourceVa);

    native private static long createCopy(long originalVa);

    native private static long createDefault();

    native private static void free(long settingsVa);

    native private static boolean getDrawBoundingBox(long settingsVa);

    native private static boolean getDrawCenterOfMassTransform(long settingsVa);

    native private static boolean getDrawGetSupportFunction(long settingsVa);

    native private static boolean getDrawGetSupportingFace(long settingsVa);

    native private static boolean getDrawMassAndInertia(long settingsVa);

    native private static boolean getDrawShape(long settingsVa);

    native private static int getDrawShapeColor(long settingsVa);

    native private static boolean getDrawShapeWireframe(long settingsVa);

    native private static boolean getDrawSleepStats(long settingsVa);

    native private static boolean getDrawSoftBodyBendConstraints(
            long settingsVa);

    native private static int getDrawSoftBodyConstraintColor(long settingsVa);

    native private static boolean getDrawSoftBodyEdgeConstraints(
            long settingsVa);

    native private static boolean getDrawSoftBodyLraConstraints(
            long settingsVa);

    native private static boolean getDrawSoftBodyPredictedBounds(
            long settingsVa);

    native private static boolean getDrawSoftBodyRodBendTwistConstraints(
            long settingsVa);

    native private static boolean getDrawSoftBodyRods(long settingsVa);

    native private static boolean getDrawSoftBodyRodStates(long settingsVa);

    native private static boolean getDrawSoftBodySkinConstraints(
            long settingsVa);

    native private static boolean getDrawSoftBodyVertexVelocities(
            long settingsVa);

    native private static boolean getDrawSoftBodyVertices(long settingsVa);

    native private static boolean getDrawSoftBodyVolumeConstraints(
            long settingsVa);

    native private static boolean getDrawSupportDirection(long settingsVa);

    native private static boolean getDrawVelocity(long settingsVa);

    native private static boolean getDrawWorldTransform(long settingsVa);

    native private static void setDrawBoundingBox(
            long settingsVa, boolean draw);

    native private static void setDrawCenterOfMassTransform(
            long settingsVa, boolean draw);

    native private static void setDrawGetSupportFunction(
            long settingsVa, boolean draw);

    native private static void setDrawGetSupportingFace(
            long settingsVa, boolean draw);

    native private static void setDrawMassAndInertia(
            long settingsVa, boolean draw);

    native private static void setDrawShape(long settingsVa, boolean draw);

    native private static void setDrawShapeColor(long settingsVa, int ordinal);

    native private static void setDrawShapeWireframe(
            long settingsVa, boolean draw);

    native private static void setDrawSleepStats(long settingsVa, boolean draw);

    native private static void setDrawSoftBodyBendConstraints(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyConstraintColor(
            long settingsVa, int ordinal);

    native private static void setDrawSoftBodyEdgeConstraints(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyLraConstraints(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyPredictedBounds(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyRodBendTwistConstraints(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyRods(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyRodStates(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodySkinConstraints(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyVertexVelocities(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyVertices(
            long settingsVa, boolean draw);

    native private static void setDrawSoftBodyVolumeConstraints(
            long settingsVa, boolean draw);

    native private static void setDrawSupportDirection(
            long settingsVa, boolean draw);

    native private static void setDrawVelocity(long settingsVa, boolean draw);

    native private static void setDrawWorldTransform(
            long settingsVa, boolean draw);
}
