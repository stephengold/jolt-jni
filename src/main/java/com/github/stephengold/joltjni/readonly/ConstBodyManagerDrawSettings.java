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

import com.github.stephengold.joltjni.enumerate.EShapeColor;
import com.github.stephengold.joltjni.enumerate.ESoftBodyConstraintColor;

/**
 * Read-only access to a {@code BodyManagerDrawSettings} object. (native type:
 * const BodyManager::DrawSettings)
 *
 * @author Stephen Gold sgold@sonic.net
 */
public interface ConstBodyManagerDrawSettings extends ConstJoltPhysicsObject {
    /**
     * Test whether to visualize the bounding box of each body. The settings are
     * unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawBoundingBox();

    /**
     * Test whether to visualize the center of mass of each body. The settings
     * are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawCenterOfMassTransform();

    /**
     * Test whether to visualize the {@code GetSupport()} function. The settings
     * are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawGetSupportFunction();

    /**
     * Test whether to visualize faces that were found to be colliding. The
     * settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawGetSupportingFace();

    /**
     * Test whether to visualize the inertia of each body as its box equivalent.
     * The settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawMassAndInertia();

    /**
     * Test whether to visualize the shape of each body. The settings are
     * unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawShape();

    /**
     * Return the coloring scheme for shapes. The settings are unaffected.
     *
     * @return an enum value (not {@code null})
     */
    EShapeColor getDrawShapeColor();

    /**
     * Test whether to draw wireframes when {@code mDrawShapes} is {@code true}.
     * The settings are unaffected.
     *
     * @return {@code true} if wireframe, otherwise {@code false}
     */
    boolean getDrawShapeWireframe();

    /**
     * Test whether to visualize the sleep-algorithm state of each body. The
     * settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSleepStats();

    /**
     * Test whether to visualize the bend constraints of each soft body. The
     * settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyBendConstraints();

    /**
     * Return the coloring scheme for soft-body constraints. The settings are
     * unaffected.
     *
     * @return an enum value (not {@code null})
     */
    ESoftBodyConstraintColor getDrawSoftBodyConstraintColor();

    /**
     * Test whether to visualize the edge constraints of each soft body. The
     * settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyEdgeConstraints();

    /**
     * Test whether to visualize the LRA constraints of each soft body. The
     * settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyLraConstraints();

    /**
     * Test whether to visualize the predicted bounds of each soft body. The
     * settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyPredictedBounds();

    /**
     * Test whether to visualize the rod bend/twist constraints of each soft
     * body. The settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyRodBendTwistConstraints();

    /**
     * Test whether to visualize the rods of each soft body. The settings are
     * unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyRods();

    /**
     * Test whether to visualize the rod orientations and angular velocities of
     * each soft body. The settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyRodStates();

    /**
     * Test whether to visualize the skin constraints of each soft body. The
     * settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodySkinConstraints();

    /**
     * Test whether to visualize the velocities of the vertices of each soft
     * body. The settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyVertexVelocities();

    /**
     * Test whether to visualize the vertices of each soft body. The settings
     * are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyVertices();

    /**
     * Test whether to visualize the volume constraints of each soft body. The
     * settings are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSoftBodyVolumeConstraints();

    /**
     * Test whether to visualize the direction mapped to a specific point when
     * {@code mDrawGetSupportFunction} is {@code true}. The settings are
     * unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawSupportDirection();

    /**
     * Test whether to visualize the velocity vector of each body. The settings
     * are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawVelocity();

    /**
     * Test whether to visualize the world transform of each body. The settings
     * are unaffected.
     *
     * @return {@code true} if visualized, otherwise {@code false}
     */
    boolean getDrawWorldTransform();
}
