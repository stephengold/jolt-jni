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
package testjoltjni.junit;

import com.github.stephengold.joltjni.AaBox;
import com.github.stephengold.joltjni.AaBoxCast;
import com.github.stephengold.joltjni.BodyCreationSettings;
import com.github.stephengold.joltjni.BodyFilter;
import com.github.stephengold.joltjni.BodyIdArray;
import com.github.stephengold.joltjni.BodyManagerDrawSettings;
import com.github.stephengold.joltjni.BoxShape;
import com.github.stephengold.joltjni.BoxShapeSettings;
import com.github.stephengold.joltjni.BroadPhaseLayerFilter;
import com.github.stephengold.joltjni.CollisionGroup;
import com.github.stephengold.joltjni.ConnectedConstraint;
import com.github.stephengold.joltjni.ContactListenerList;
import com.github.stephengold.joltjni.ContactSettings;
import com.github.stephengold.joltjni.FilteredContactListener;
import com.github.stephengold.joltjni.GroupFilterTable;
import com.github.stephengold.joltjni.JobSystem;
import com.github.stephengold.joltjni.JobSystemSingleThreaded;
import com.github.stephengold.joltjni.JobSystemThreadPool;
import com.github.stephengold.joltjni.Jolt;
import com.github.stephengold.joltjni.LinearCurve;
import com.github.stephengold.joltjni.MassProperties;
import com.github.stephengold.joltjni.Mat44;
import com.github.stephengold.joltjni.MotionProperties;
import com.github.stephengold.joltjni.ObjectLayerPairFilterTable;
import com.github.stephengold.joltjni.PulleyConstraintSettings;
import com.github.stephengold.joltjni.Quat;
import com.github.stephengold.joltjni.RVec3;
import com.github.stephengold.joltjni.SkinWeight;
import com.github.stephengold.joltjni.Sphere;
import com.github.stephengold.joltjni.SphereShape;
import com.github.stephengold.joltjni.SpringSettings;
import com.github.stephengold.joltjni.TempAllocator;
import com.github.stephengold.joltjni.TempAllocatorImpl;
import com.github.stephengold.joltjni.TempAllocatorImplWithMallocFallback;
import com.github.stephengold.joltjni.TempAllocatorMalloc;
import com.github.stephengold.joltjni.Vec3;
import com.github.stephengold.joltjni.enumerate.EAllowedDofs;
import com.github.stephengold.joltjni.enumerate.EFilterMode;
import com.github.stephengold.joltjni.enumerate.EMotionQuality;
import com.github.stephengold.joltjni.enumerate.EMotionType;
import com.github.stephengold.joltjni.enumerate.EOverrideMassProperties;
import com.github.stephengold.joltjni.enumerate.EShapeColor;
import com.github.stephengold.joltjni.enumerate.ESoftBodyConstraintColor;
import com.github.stephengold.joltjni.enumerate.ESpringMode;
import com.github.stephengold.joltjni.readonly.ConstAaBox;
import com.github.stephengold.joltjni.readonly.ConstBodyCreationSettings;
import com.github.stephengold.joltjni.readonly.ConstBodyManagerDrawSettings;
import com.github.stephengold.joltjni.readonly.ConstBoxShapeSettings;
import com.github.stephengold.joltjni.readonly.ConstConnectedConstraint;
import com.github.stephengold.joltjni.readonly.ConstContactSettings;
import com.github.stephengold.joltjni.readonly.ConstLinearCurve;
import com.github.stephengold.joltjni.readonly.ConstMassProperties;
import com.github.stephengold.joltjni.readonly.ConstMotionProperties;
import com.github.stephengold.joltjni.readonly.ConstShape;
import com.github.stephengold.joltjni.readonly.ConstShapeSettings;
import com.github.stephengold.joltjni.readonly.ConstSphere;
import com.github.stephengold.joltjni.readonly.ConstSpringSettings;
import com.github.stephengold.joltjni.readonly.Vec3Arg;
import com.github.stephengold.joltjni.std.IntPair;
import com.github.stephengold.joltjni.vhacd.FillMode;
import com.github.stephengold.joltjni.vhacd.Parameters;
import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.List;
import org.junit.Assert;
import org.junit.Test;
import testjoltjni.TestUtils;

/**
 * Automated JUnit4 tests for creation, destruction, accessors, and defaults of
 * miscellaneous Jolt-JNI classes.
 * <p>
 * For hair-related classes, see Test015.
 * <p>
 * For {@code PhysicsSettings} and {@code PhysicsSystem}, see Test004.
 * <p>
 * For {@code TwoBodyConstraintSettings} subclasses, see Test005.
 * <p>
 * For {@code ShapeSettings} subclasses, see Test006.
 * <p>
 * For {@code Shape} subclasses, see Test007.
 * <p>
 * For soft-body related classes, see Test017.
 * <p>
 * For vehicle-related classes, see Test014.
 * <p>
 * For collision-related classes, see Test018.
 * <p>
 * For character-related classes, see Test019.
 *
 * @author Stephen Gold sgold@sonic.net
 */
public class Test003 {
    // *************************************************************************
    // new methods exposed

    /**
     * Test object creation, destruction, accessors, and defaults.
     */
    @Test
    public void test003() {
        TestUtils.loadNativeLibrary();
        TestUtils.initializeNativeLibrary();

        doAaBox();
        doAaBoxCast();
        doBodyCreationSettings();
        doBodyIdArray();
        if (Jolt.implementsDebugRendering()) {
            doBodyManagerDrawSettings();
        }
        doConnectedConstraint();
        doContactListenerList();
        doContactSettings();
        doFilteredContactListener();
        doIntPair();
        doJobSystemSingleThreaded();
        doJobSystemThreadPool();
        doLinearCurve();
        doMassProperties();
        doMotionProperties();
        doParameters();
        doSkinWeight();
        doSphere();
        doSpringSettings();
        doTempAllocatorImpl();
        doTempAllocatorImplWithMallocFallback();
        doTempAllocatorMalloc();

        TestUtils.cleanup();
    }
    // *************************************************************************
    // Java private methods

    /**
     * Test the {@code AaBox} class.
     */
    private static void doAaBox() {
        { // no-arg constructor:
            AaBox box = new AaBox();

            Assert.assertTrue(box.hasAssignedNativeObject());
            Assert.assertTrue(box.ownsNativeObject());
            Assert.assertNotEquals(0L, box.va());

            Assert.assertFalse(box.isValid());

            TestUtils.testClose(box);
        }
        {
            AaBox box = AaBox.sBiggest();

            Assert.assertTrue(box.hasAssignedNativeObject());
            Assert.assertTrue(box.ownsNativeObject());
            Assert.assertNotEquals(0L, box.va());

            TestUtils.assertEquals(0f, 0f, 0f, box.getCenter(), 0f);
            float halfMax = 0.5f * Float.MAX_VALUE;
            TestUtils.assertEquals(
                    halfMax, halfMax, halfMax, box.getExtent(), 0f);
            TestUtils.assertEquals(halfMax, halfMax, halfMax, box.getMax(), 0f);
            TestUtils.assertEquals(
                    -halfMax, -halfMax, -halfMax, box.getMin(), 0f);
            TestUtils.assertEquals(Float.MAX_VALUE, Float.MAX_VALUE,
                    Float.MAX_VALUE, box.getSize(), 0f);
            Assert.assertTrue(box.isValid());

            TestUtils.testClose(box);
        }
        { // min-max constructor:
            Vec3Arg max = new Vec3(4f, 5f, 6f);
            Vec3Arg min = new Vec3(1f, 2f, 3f);
            AaBox box = new AaBox(min, max);

            Assert.assertTrue(box.hasAssignedNativeObject());
            Assert.assertTrue(box.ownsNativeObject());
            Assert.assertNotEquals(0L, box.va());

            TestUtils.assertEquals(2.5f, 3.5f, 4.5f, box.getCenter(), 0f);
            TestUtils.assertEquals(4f, 5f, 6f, box.getMax(), 0f);
            TestUtils.assertEquals(1.5f, 1.5f, 1.5f, box.getExtent(), 0f);
            TestUtils.assertEquals(1f, 2f, 3f, box.getMin(), 0f);
            TestUtils.assertEquals(3f, 3f, 3f, box.getSize(), 0f);
            Assert.assertTrue(box.isValid());

            TestUtils.testClose(box);
        }
        { // center-and-extent constructor:
            Vec3Arg center = new Vec3(4f, 3f, 2f);
            float radius = 5f;
            AaBox box = new AaBox(center, radius);

            Assert.assertTrue(box.hasAssignedNativeObject());
            Assert.assertTrue(box.ownsNativeObject());
            Assert.assertNotEquals(0L, box.va());

            Equivalent.vec3(center, box.getCenter(), 0f);
            TestUtils.assertEquals(9f, 8f, 7f, box.getMax(), 0f);
            TestUtils.assertEquals(radius, radius, radius, box.getExtent(), 0f);
            TestUtils.assertEquals(-1f, -2f, -3f, box.getMin(), 0f);
            TestUtils.assertEquals(10f, 10f, 10f, box.getSize(), 0f);
            Assert.assertTrue(box.isValid());

            TestUtils.testClose(box);
        }

        System.gc();
    }

    /**
     * Test the {@code AaBoxCast} class.
     */
    private static void doAaBoxCast() {
        AaBoxCast cast = new AaBoxCast();

        Assert.assertTrue(cast.hasAssignedNativeObject());
        Assert.assertTrue(cast.ownsNativeObject());
        Assert.assertNotEquals(0L, cast.va());

        Assert.assertFalse(cast.getBox().isValid());
        TestUtils.assertEquals(0f, 0f, 0f, cast.getDirection(), 0f);

        ConstAaBox box = new AaBox(new Vec3(1f, 2f, 3f), new Vec3(4f, 5f, 6f));
        cast.setBox(box);
        cast.setDirection(new Vec3(7f, 8f, 9f));

        TestUtils.assertEquals(1f, 2f, 3f, cast.getBox().getMin(), 0f);
        TestUtils.assertEquals(4f, 5f, 6f, cast.getBox().getMax(), 0f);
        TestUtils.assertEquals(7f, 8f, 9f, cast.getDirection(), 0f);

        TestUtils.testClose(box, cast);

        System.gc();
    }

    /**
     * Test the {@code BodyCreationSettings} class.
     */
    private static void doBodyCreationSettings() {
        { // no-arg constructor:
            BodyCreationSettings bcs = new BodyCreationSettings();

            Assert.assertNull(bcs.getMassProperties());
            Assert.assertNull(bcs.getShape());
            Assert.assertNull(bcs.getShapeSettings());
            testBcsDefaults(bcs);
            testBcsSetters(bcs);

            TestUtils.testClose(bcs);
        }
        { // copy constructor:
            ConstBodyCreationSettings original = new BodyCreationSettings();
            BodyCreationSettings copy = new BodyCreationSettings(original);

            Assert.assertNull(copy.getMassProperties());
            Assert.assertNull(copy.getShape());
            Assert.assertNull(copy.getShapeSettings());
            testBcsDefaults(copy);
            testBcsSetters(copy);

            TestUtils.testClose(copy, original);
        }
        { // constructed from a ShapeSettings:
            ConstBoxShapeSettings ss = new BoxShapeSettings(1f, 1f, 1f);
            int objectLayer = 0;
            BodyCreationSettings bcs = new BodyCreationSettings(ss,
                    new RVec3(), new Quat(), EMotionType.Dynamic, objectLayer);

            MassProperties actualMp = bcs.getMassProperties();
            Assert.assertNotNull(actualMp);

            ConstShapeSettings actualSs = bcs.getShapeSettings();
            Assert.assertEquals(ss, actualSs);

            ConstShape actualShape = bcs.getShape();
            Assert.assertTrue(actualShape instanceof BoxShape);

            testBcsDefaults(bcs);
            testBcsSetters(bcs);

            TestUtils.testClose(actualSs, actualShape, actualMp, bcs, ss);
        }
        { // constructed from a Shape:
            ConstShape shape = new SphereShape(1f);
            int objectLayer = 0;
            BodyCreationSettings bcs = new BodyCreationSettings(shape,
                    new RVec3(), new Quat(), EMotionType.Dynamic, objectLayer);

            MassProperties actualMp = bcs.getMassProperties();
            Assert.assertNotNull(actualMp);

            ConstShape actualShape = bcs.getShape();
            Assert.assertEquals(shape, actualShape);

            Assert.assertNull(bcs.getShapeSettings());
            testBcsDefaults(bcs);
            testBcsSetters(bcs);

            TestUtils.testClose(actualShape, actualMp, bcs, shape);
        }

        System.gc();
    }

    /**
     * Test the {@code BodyIdArray} class.
     */
    private static void doBodyIdArray() {
        { // int constructor:
            BodyIdArray bodyIdArray = new BodyIdArray(3);
            Assert.assertEquals(3, bodyIdArray.length());
            Assert.assertTrue(bodyIdArray.hasAssignedNativeObject());
            Assert.assertTrue(bodyIdArray.ownsNativeObject());
            Assert.assertNotEquals(0L, bodyIdArray.va());

            bodyIdArray.set(0, 2);
            bodyIdArray.set(1, 4);
            bodyIdArray.set(2, 10);

            Assert.assertEquals(2, bodyIdArray.get(0));
            Assert.assertEquals(4, bodyIdArray.get(1));
            Assert.assertEquals(10, bodyIdArray.get(2));

            TestUtils.testClose(bodyIdArray);
        }
        { // int[] constructor:
            int[] idArray = {1, 5, 7, 19, 28, 49};
            BodyIdArray bodyIdArray = new BodyIdArray(idArray);
            int bodyIdArrayLength = bodyIdArray.length();

            Assert.assertEquals(idArray.length, bodyIdArrayLength);
            Assert.assertTrue(bodyIdArray.hasAssignedNativeObject());
            Assert.assertTrue(bodyIdArray.ownsNativeObject());
            Assert.assertNotEquals(0L, bodyIdArray.va());

            for (int i = 0; i < bodyIdArrayLength; i += 1) {
                int bodyId = idArray[i];
                int bodyIdRecovered = bodyIdArray.get(i);

                Assert.assertEquals(bodyId, bodyIdRecovered);
            }

            bodyIdArray.set(3, 501);
            bodyIdArray.set(2, 689);
            bodyIdArray.set(0, 600);

            Assert.assertEquals(501, bodyIdArray.get(3));
            Assert.assertEquals(689, bodyIdArray.get(2));
            Assert.assertEquals(600, bodyIdArray.get(0));

            TestUtils.testClose(bodyIdArray);
        }
        { // IntBuffer constructor:
            IntBuffer idBuffer = Jolt.newDirectIntBuffer(3);
            idBuffer.put(2);
            idBuffer.put(5);
            idBuffer.put(6);

            BodyIdArray bodyIdArray = new BodyIdArray(idBuffer);
            Assert.assertTrue(bodyIdArray.hasAssignedNativeObject());
            Assert.assertTrue(bodyIdArray.ownsNativeObject());
            Assert.assertNotEquals(0L, bodyIdArray.va());

            Assert.assertEquals(3, bodyIdArray.length());
            Assert.assertEquals(2, bodyIdArray.get(0));
            Assert.assertEquals(5, bodyIdArray.get(1));
            Assert.assertEquals(6, bodyIdArray.get(2));

            bodyIdArray.set(0, 20);
            bodyIdArray.set(1, 65);

            Assert.assertEquals(20, bodyIdArray.get(0));
            Assert.assertEquals(65, bodyIdArray.get(1));

            TestUtils.testClose(bodyIdArray);
        }
        { // List<Integer> constructor:
            List<Integer> idList = Arrays.asList(3, 4, 6, 7, 3, 4, 6, 102);

            BodyIdArray bodyIdArray = new BodyIdArray(idList);
            int bodyIdArrayLength = bodyIdArray.length();

            Assert.assertEquals(idList.size(), bodyIdArrayLength);
            Assert.assertTrue(bodyIdArray.hasAssignedNativeObject());
            Assert.assertTrue(bodyIdArray.ownsNativeObject());
            Assert.assertNotEquals(0L, bodyIdArray.va());

            for (int i = 0; i < bodyIdArrayLength; i += 1) {
                int bodyId = idList.get(i);
                int bodyIdRecovered = bodyIdArray.get(i);

                Assert.assertEquals(bodyId, bodyIdRecovered);
            }

            bodyIdArray.set(0, 501);
            bodyIdArray.set(2, 689);
            bodyIdArray.set(5, 600);

            Assert.assertEquals(501, bodyIdArray.get(0));
            Assert.assertEquals(689, bodyIdArray.get(2));
            Assert.assertEquals(600, bodyIdArray.get(5));

            TestUtils.testClose(bodyIdArray);
        }

        System.gc();
    }

    /**
     * Test the {@code BodyManagerDrawSettings} class.
     */
    private static void doBodyManagerDrawSettings() {
        BodyManagerDrawSettings settings = new BodyManagerDrawSettings();
        testBmdsDefaults(settings);

        BodyManagerDrawSettings copy = new BodyManagerDrawSettings(settings);
        testBmdsSetters(settings);
        testBmdsDefaults(copy);
        settings.set(copy);
        testBmdsDefaults(settings);

        TestUtils.testClose(copy, settings);
        System.gc();
    }

    /**
     * Test the {@code ConnectedConstraint} class.
     */
    private static void doConnectedConstraint() {
        ConnectedConstraint constraint = new ConnectedConstraint();
        testConnectedConstraintDefaults(constraint);

        ConnectedConstraint copy = new ConnectedConstraint(constraint);
        testConnectedConstraintSetters(constraint);
        testConnectedConstraintDefaults(copy);
        constraint.set(copy);
        testConnectedConstraintDefaults(constraint);

        TestUtils.testClose(copy, constraint);
        System.gc();
    }

    /**
     * Test the {@code ContactListenerList} class.
     */
    private static void doContactListenerList() {
        ContactListenerList list = new ContactListenerList();

        testContactListenerListDefaults(list);

        TestUtils.testClose(list);
        System.gc();
    }

    /**
     * Test the {@code ContactSettings} class.
     */
    private static void doContactSettings() {
        ContactSettings settings = new ContactSettings();

        testContactSettingsDefaults(settings);
        testContactSettingsSetters(settings);

        TestUtils.testClose(settings);
        System.gc();
    }

    /**
     * Test the {@code FilteredContactListener} class.
     */
    private static void doFilteredContactListener() {
        FilteredContactListener listener = new FilteredContactListener();

        testFilteredContactListenerDefaults(listener);
        testFilteredContactListenerSetters(listener);

        TestUtils.testClose(listener);
        System.gc();
    }

    /**
     * Test the {@code IntPair} class.
     */
    private static void doIntPair() {
        IntPair pair = new IntPair(3, -1);
        Assert.assertTrue(pair.hasAssignedNativeObject());
        Assert.assertTrue(pair.ownsNativeObject());
        Assert.assertNotEquals(0L, pair.va());

        Assert.assertEquals(3, pair.get(0));
        Assert.assertEquals(-1, pair.get(1));

        TestUtils.testClose(pair);
        System.gc();
    }

    /**
     * Test the {@code JobSystemSingleThreaded} class.
     */
    private static void doJobSystemSingleThreaded() {
        JobSystem jobSystem = new JobSystemSingleThreaded(Jolt.cMaxPhysicsJobs);

        Assert.assertEquals(1, jobSystem.getMaxConcurrency());
        Assert.assertTrue(jobSystem.hasAssignedNativeObject());
        Assert.assertTrue(jobSystem.ownsNativeObject());
        Assert.assertNotEquals(0L, jobSystem.va());

        TestUtils.testClose(jobSystem);
        System.gc();
    }

    /**
     * Test the {@code JobSystemThreadPool} class.
     */
    private static void doJobSystemThreadPool() {
        JobSystemThreadPool jobSystem = new JobSystemThreadPool(
                Jolt.cMaxPhysicsJobs, Jolt.cMaxPhysicsBarriers);

        int numCpus = Runtime.getRuntime().availableProcessors();
        Assert.assertEquals(numCpus, jobSystem.getMaxConcurrency());

        Assert.assertTrue(jobSystem.hasAssignedNativeObject());
        Assert.assertTrue(jobSystem.ownsNativeObject());
        Assert.assertNotEquals(0L, jobSystem.va());

        jobSystem.setNumThreads(3);
        Assert.assertEquals(4, jobSystem.getMaxConcurrency());

        TestUtils.testClose(jobSystem);
        System.gc();
    }

    /**
     * Test the {@code LinearCurve} class.
     */
    private static void doLinearCurve() {
        LinearCurve curve = new LinearCurve();

        testLinearCurveDefaults(curve);
        testLinearCurveSetters(curve);

        TestUtils.testClose(curve);
        System.gc();
    }

    /**
     * Test the {@code MassProperties} class.
     */
    private static void doMassProperties() {
        MassProperties props = new MassProperties();

        testMpDefaults(props);
        testMpSetters(props);

        TestUtils.testClose(props);
        System.gc();
    }

    /**
     * Test the {@code MotionProperties} class.
     */
    private static void doMotionProperties() {
        MotionProperties props = new MotionProperties();

        testMotionDefaults(props);
        testMotionSetters(props);

        TestUtils.testClose(props);
        System.gc();
    }

    /**
     * Test the {@code Parameters} class.
     */
    private static void doParameters() {
        Parameters parameters = new Parameters();

        testParametersDefaults(parameters);
        testParametersSetters(parameters);

        TestUtils.testClose(parameters);
        System.gc();
    }

    /**
     * Test the {@code SkinWeight} class.
     */
    private static void doSkinWeight() {
        SkinWeight weight = new SkinWeight();
        testSkinWeightDefaults(weight);

        TestUtils.testClose(weight);
        System.gc();
    }

    /**
     * Test the {@code Sphere} class.
     */
    private static void doSphere() {
        Sphere sphere = new Sphere();
        testSphereDefaults(sphere);

        TestUtils.testClose(sphere);
        System.gc();
    }

    /**
     * Test the {@code SpringSettings} class.
     */
    private static void doSpringSettings() {
        SpringSettings ss = new SpringSettings();

        testSpringSettingsDefaults(ss);
        testSpringSettingsSetters(ss);

        TestUtils.testClose(ss);
        System.gc();
    }

    /**
     * Test the {@code TempAllocatorImpl} class.
     */
    private static void doTempAllocatorImpl() {
        int numBytes = 1 << 8;
        TempAllocator tempAllocator = new TempAllocatorImpl(numBytes);

        Assert.assertTrue(tempAllocator.hasAssignedNativeObject());
        Assert.assertTrue(tempAllocator.ownsNativeObject());
        Assert.assertNotEquals(0L, tempAllocator.va());

        TestUtils.testClose(tempAllocator);
        System.gc();
    }

    /**
     * Test the {@code TempAllocatorImplWithMallocFallback} class.
     */
    private static void doTempAllocatorImplWithMallocFallback() {
        int numBytes = 1 << 8;
        TempAllocator tempAllocator
                = new TempAllocatorImplWithMallocFallback(numBytes);

        Assert.assertTrue(tempAllocator.hasAssignedNativeObject());
        Assert.assertTrue(tempAllocator.ownsNativeObject());
        Assert.assertNotEquals(0L, tempAllocator.va());

        TestUtils.testClose(tempAllocator);
        System.gc();
    }

    /**
     * Test the {@code TempAllocatorMalloc} class.
     */
    private static void doTempAllocatorMalloc() {
        TempAllocator tempAllocator = new TempAllocatorMalloc();

        Assert.assertTrue(tempAllocator.hasAssignedNativeObject());
        Assert.assertTrue(tempAllocator.ownsNativeObject());
        Assert.assertNotEquals(0L, tempAllocator.va());

        TestUtils.testClose(tempAllocator);
        System.gc();
    }

    /**
     * Test the getters and defaults of the specified
     * {@code BodyCreationSettings}.
     *
     * @param bcs the settings to test (not {@code null}, unaffected)
     */
    private static void testBcsDefaults(ConstBodyCreationSettings bcs) {
        Assert.assertTrue(bcs.hasAssignedNativeObject());
        Assert.assertTrue(bcs.ownsNativeObject());

        Assert.assertFalse(bcs.getAllowDynamicOrKinematic());
        Assert.assertEquals(EAllowedDofs.All, bcs.getAllowedDofs());
        Assert.assertTrue(bcs.getAllowSleeping());
        Assert.assertEquals(0.05f, bcs.getAngularDamping(), 0f);
        TestUtils.assertEquals(0f, 0f, 0f, bcs.getAngularVelocity(), 0f);
        Assert.assertFalse(bcs.getApplyGyroscopicForce());
        Assert.assertFalse(bcs.getCollideKinematicVsNonDynamic());
        Assert.assertNull(bcs.getCollisionGroup().getGroupFilter());
        Assert.assertEquals(CollisionGroup.cInvalidGroup,
                bcs.getCollisionGroup().getGroupId());
        Assert.assertEquals(CollisionGroup.cInvalidSubGroup,
                bcs.getCollisionGroup().getSubGroupId());
        Assert.assertFalse(bcs.getEnhancedInternalEdgeRemoval());
        Assert.assertEquals(0.2f, bcs.getFriction(), 0f);
        Assert.assertEquals(1f, bcs.getGravityFactor(), 0f);
        Assert.assertEquals(1f, bcs.getInertiaMultiplier(), 0f);
        Assert.assertFalse(bcs.getIsSensor());
        Assert.assertEquals(0.05f, bcs.getLinearDamping(), 0f);
        TestUtils.assertEquals(0f, 0f, 0f, bcs.getLinearVelocity(), 0f);
        // caller should test getMassProperties()
        testMpDefaults(bcs.getMassPropertiesOverride());
        Assert.assertEquals(15 * Math.PI, bcs.getMaxAngularVelocity(), 1e-6f);
        Assert.assertEquals(500f, bcs.getMaxLinearVelocity(), 0f);
        Assert.assertEquals(EMotionQuality.Discrete, bcs.getMotionQuality());
        Assert.assertEquals(0, bcs.getNumPositionStepsOverride());
        Assert.assertEquals(0, bcs.getNumVelocityStepsOverride());
        Assert.assertEquals(EMotionType.Dynamic, bcs.getMotionType());
        Assert.assertEquals(0, bcs.getObjectLayer());
        Assert.assertEquals(EOverrideMassProperties.CalculateMassAndInertia,
                bcs.getOverrideMassProperties());
        TestUtils.assertEquals(0f, 0f, 0f, bcs.getPosition(), 0f);
        Assert.assertEquals(0f, bcs.getRestitution(), 0f);
        TestUtils.assertEquals(0f, 0f, 0f, 1f, bcs.getRotation(), 0f);
        // caller should test getShape() and getShapeSettings()
        Assert.assertTrue(bcs.getUseManifoldReduction());
        Assert.assertEquals(0L, bcs.getUserData());
        Assert.assertTrue(bcs.hasMassProperties());
    }

    /**
     * Test the setters of the specified {@code BodyCreationSettings}.
     *
     * @param bcs the settings to test (not {@code null}, modified)
     */
    private static void testBcsSetters(BodyCreationSettings bcs) {
        bcs.setAllowDynamicOrKinematic(true);
        bcs.setAllowedDofs(EAllowedDofs.Plane2D);
        bcs.setAllowSleeping(false);
        bcs.setAngularDamping(0.01f);
        bcs.setAngularVelocity(0.02f, 0.03f, 0.04f);
        bcs.setApplyGyroscopicForce(true);
        bcs.setCollideKinematicVsNonDynamic(true);

        GroupFilterTable filter = new GroupFilterTable();
        CollisionGroup group = new CollisionGroup(filter, 2, 3);
        bcs.setCollisionGroup(group);

        bcs.setEnhancedInternalEdgeRemoval(true);
        bcs.setFriction(0.05f);
        bcs.setGravityFactor(0.06f);
        bcs.setInertiaMultiplier(0.065f);
        bcs.setIsSensor(true);
        bcs.setLinearDamping(0.07f);
        bcs.setLinearVelocity(0.08f, 0.09f, 0.1f);
        bcs.setMaxAngularVelocity(0.101f);
        bcs.setMaxLinearVelocity(0.102f);
        bcs.setMotionQuality(EMotionQuality.LinearCast);
        bcs.setMotionType(EMotionType.Kinematic);
        bcs.setNumPositionStepsOverride(103);
        bcs.setNumVelocityStepsOverride(105);
        bcs.setObjectLayer(65_535);
        bcs.setOverrideMassProperties(
                EOverrideMassProperties.MassAndInertiaProvided);
        bcs.setPosition(new RVec3(0.12, 0.13, 0.14));
        bcs.setRestitution(0.15f);
        bcs.setRotation(new Quat(0.6f, 0f, 0f, 0.8f));
        bcs.setUseManifoldReduction(false);
        bcs.setUserData(20L);

        // Verify the new parameter values:
        Assert.assertTrue(bcs.getAllowDynamicOrKinematic());
        Assert.assertEquals(EAllowedDofs.Plane2D, bcs.getAllowedDofs());
        Assert.assertFalse(bcs.getAllowSleeping());
        Assert.assertEquals(0.01f, bcs.getAngularDamping(), 0f);
        TestUtils.assertEquals(
                0.02f, 0.03f, 0.04f, bcs.getAngularVelocity(), 0f);
        Assert.assertTrue(bcs.getApplyGyroscopicForce());
        Assert.assertTrue(bcs.getCollideKinematicVsNonDynamic());
        Equivalent.collisionGroup(group, bcs.getCollisionGroup());
        Assert.assertTrue(bcs.getEnhancedInternalEdgeRemoval());
        Assert.assertEquals(0.05f, bcs.getFriction(), 0f);
        Assert.assertEquals(0.06f, bcs.getGravityFactor(), 0f);
        Assert.assertEquals(0.065f, bcs.getInertiaMultiplier(), 0f);
        Assert.assertTrue(bcs.getIsSensor());
        Assert.assertEquals(0.07f, bcs.getLinearDamping(), 0f);
        TestUtils.assertEquals(0.08f, 0.09f, 0.1f, bcs.getLinearVelocity(), 0f);
        Assert.assertEquals(0.101f, bcs.getMaxAngularVelocity(), 0f);
        Assert.assertEquals(0.102f, bcs.getMaxLinearVelocity(), 0f);
        Assert.assertEquals(EMotionQuality.LinearCast, bcs.getMotionQuality());
        Assert.assertEquals(EMotionType.Kinematic, bcs.getMotionType());
        Assert.assertEquals(103, bcs.getNumPositionStepsOverride());
        Assert.assertEquals(105, bcs.getNumVelocityStepsOverride());
        Assert.assertEquals(65_535, bcs.getObjectLayer());
        Assert.assertEquals(EOverrideMassProperties.MassAndInertiaProvided,
                bcs.getOverrideMassProperties());
        TestUtils.assertEquals(0.12f, 0.13f, 0.14f, bcs.getPosition(), 0f);
        Assert.assertEquals(0.15f, bcs.getRestitution(), 0f);
        TestUtils.assertEquals(0.6f, 0f, 0f, 0.8f, bcs.getRotation(), 0f);
        Assert.assertFalse(bcs.getUseManifoldReduction());
        Assert.assertEquals(20L, bcs.getUserData());

        TestUtils.testClose(group, filter);
    }

    /**
     * Test the getters and defaults of the specified
     * {@code BodyManagerDrawSettings}.
     *
     * @param bmds the settings to test (not {@code null}, unaffected)
     */
    private static void testBmdsDefaults(ConstBodyManagerDrawSettings bmds) {
        Assert.assertTrue(bmds.hasAssignedNativeObject());
        Assert.assertTrue(bmds.ownsNativeObject());

        Assert.assertFalse(bmds.getDrawBoundingBox());
        Assert.assertFalse(bmds.getDrawCenterOfMassTransform());
        Assert.assertFalse(bmds.getDrawGetSupportFunction());
        Assert.assertFalse(bmds.getDrawGetSupportingFace());
        Assert.assertFalse(bmds.getDrawMassAndInertia());
        Assert.assertTrue(bmds.getDrawShape());
        Assert.assertEquals(EShapeColor.MotionTypeColor,
                bmds.getDrawShapeColor());
        Assert.assertFalse(bmds.getDrawShapeWireframe());
        Assert.assertFalse(bmds.getDrawSleepStats());
        Assert.assertFalse(bmds.getDrawSoftBodyBendConstraints());
        Assert.assertEquals(ESoftBodyConstraintColor.ConstraintType,
                bmds.getDrawSoftBodyConstraintColor());
        Assert.assertFalse(bmds.getDrawSoftBodyEdgeConstraints());
        Assert.assertFalse(bmds.getDrawSoftBodyLraConstraints());
        Assert.assertFalse(bmds.getDrawSoftBodyPredictedBounds());
        Assert.assertFalse(bmds.getDrawSoftBodyRodBendTwistConstraints());
        Assert.assertFalse(bmds.getDrawSoftBodyRods());
        Assert.assertFalse(bmds.getDrawSoftBodyRodStates());
        Assert.assertFalse(bmds.getDrawSoftBodySkinConstraints());
        Assert.assertFalse(bmds.getDrawSoftBodyVertexVelocities());
        Assert.assertFalse(bmds.getDrawSoftBodyVertices());
        Assert.assertFalse(bmds.getDrawSoftBodyVolumeConstraints());
        Assert.assertFalse(bmds.getDrawSupportDirection());
        Assert.assertFalse(bmds.getDrawVelocity());
        Assert.assertFalse(bmds.getDrawWorldTransform());
    }

    /**
     * Test the setters of the specified {@code BodyManagerDrawSettings}.
     *
     * @param bmds the settings to test (not {@code null}, modified)
     */
    private static void testBmdsSetters(BodyManagerDrawSettings bmds) {
        bmds.setDrawBoundingBox(true);
        Assert.assertTrue(bmds.getDrawBoundingBox());
        bmds.setDrawBoundingBox(false);

        bmds.setDrawCenterOfMassTransform(true);
        Assert.assertTrue(bmds.getDrawCenterOfMassTransform());
        bmds.setDrawCenterOfMassTransform(false);

        bmds.setDrawGetSupportFunction(true);
        Assert.assertTrue(bmds.getDrawGetSupportFunction());
        bmds.setDrawGetSupportFunction(false);

        bmds.setDrawGetSupportingFace(true);
        Assert.assertTrue(bmds.getDrawGetSupportingFace());
        bmds.setDrawGetSupportingFace(false);

        bmds.setDrawMassAndInertia(true);
        Assert.assertTrue(bmds.getDrawMassAndInertia());
        bmds.setDrawMassAndInertia(false);

        bmds.setDrawShape(false);
        Assert.assertFalse(bmds.getDrawShape());

        bmds.setDrawShapeColor(EShapeColor.IslandColor);
        Assert.assertEquals(EShapeColor.IslandColor,
                bmds.getDrawShapeColor());

        bmds.setDrawShapeWireframe(true);
        Assert.assertTrue(bmds.getDrawShapeWireframe());
        bmds.setDrawShapeWireframe(false);

        bmds.setDrawSleepStats(true);
        Assert.assertTrue(bmds.getDrawSleepStats());
        bmds.setDrawSleepStats(false);

        bmds.setDrawSoftBodyBendConstraints(true);
        Assert.assertTrue(bmds.getDrawSoftBodyBendConstraints());
        bmds.setDrawSoftBodyBendConstraints(false);

        bmds.setDrawSoftBodyConstraintColor(
                ESoftBodyConstraintColor.ConstraintOrder);
        Assert.assertEquals(ESoftBodyConstraintColor.ConstraintOrder,
                bmds.getDrawSoftBodyConstraintColor());

        bmds.setDrawSoftBodyEdgeConstraints(true);
        Assert.assertTrue(bmds.getDrawSoftBodyEdgeConstraints());
        bmds.setDrawSoftBodyEdgeConstraints(false);

        bmds.setDrawSoftBodyLraConstraints(true);
        Assert.assertTrue(bmds.getDrawSoftBodyLraConstraints());
        bmds.setDrawSoftBodyLraConstraints(false);

        bmds.setDrawSoftBodyPredictedBounds(true);
        Assert.assertTrue(bmds.getDrawSoftBodyPredictedBounds());
        bmds.setDrawSoftBodyPredictedBounds(false);

        bmds.setDrawSoftBodyRodBendTwistConstraints(true);
        Assert.assertTrue(bmds.getDrawSoftBodyRodBendTwistConstraints());
        bmds.setDrawSoftBodyRodBendTwistConstraints(false);

        bmds.setDrawSoftBodyRods(true);
        Assert.assertTrue(bmds.getDrawSoftBodyRods());
        bmds.setDrawSoftBodyRods(false);

        bmds.setDrawSoftBodyRodStates(true);
        Assert.assertTrue(bmds.getDrawSoftBodyRodStates());
        bmds.setDrawSoftBodyRodStates(false);

        bmds.setDrawSoftBodySkinConstraints(true);
        Assert.assertTrue(bmds.getDrawSoftBodySkinConstraints());
        bmds.setDrawSoftBodySkinConstraints(false);

        bmds.setDrawSoftBodyVertexVelocities(true);
        Assert.assertTrue(bmds.getDrawSoftBodyVertexVelocities());
        bmds.setDrawSoftBodyVertexVelocities(false);

        bmds.setDrawSoftBodyVertices(true);
        Assert.assertTrue(bmds.getDrawSoftBodyVertices());
        bmds.setDrawSoftBodyVertices(false);

        bmds.setDrawSoftBodyVolumeConstraints(true);
        Assert.assertTrue(bmds.getDrawSoftBodyVolumeConstraints());
        bmds.setDrawSoftBodyVertices(false);

        bmds.setDrawSupportDirection(true);
        Assert.assertTrue(bmds.getDrawSupportDirection());
        bmds.setDrawSoftBodyVertices(false);

        bmds.setDrawVelocity(true);
        Assert.assertTrue(bmds.getDrawVelocity());
        bmds.setDrawSoftBodyVertices(false);

        bmds.setDrawWorldTransform(true);
        Assert.assertTrue(bmds.getDrawWorldTransform());
    }

    /**
     * Test the getters and defaults of the specified
     * {@code ConnectedConstraint}.
     *
     * @param constraint the constraint to test (not {@code null}, unaffected)
     */
    private static void testConnectedConstraintDefaults(
            ConstConnectedConstraint constraint) {
        Assert.assertTrue(constraint.hasAssignedNativeObject());
        Assert.assertTrue(constraint.ownsNativeObject());

        Assert.assertEquals(0, constraint.getBody1());
        Assert.assertEquals(0, constraint.getBody2());
        Assert.assertNull(constraint.getSettings());
    }

    /**
     * Test the setters of the specified {@code ConnectedConstraint}.
     *
     * @param constraint the settings to test (not {@code null}, modified)
     */
    private static void testConnectedConstraintSetters(
            ConnectedConstraint constraint) {
        constraint.setBody1(3);
        constraint.setBody2(4);
        PulleyConstraintSettings settings = new PulleyConstraintSettings();
        constraint.setSettings(settings);

        // Verify the new parameter values:
        Assert.assertEquals(3, constraint.getBody1());
        Assert.assertEquals(4, constraint.getBody2());
        Assert.assertEquals(settings, constraint.getSettings());

        TestUtils.testClose(settings);
    }

    /**
     * Test the getters and defaults of the specified
     * {@code ContactListenerList}.
     *
     * @param list the list to test (not {@code null}, unaffected)
     */
    private static void testContactListenerListDefaults(
            ContactListenerList list) {
        Assert.assertTrue(list.hasAssignedNativeObject());
        Assert.assertTrue(list.ownsNativeObject());

        Assert.assertTrue(list.empty());
        Assert.assertEquals(0, list.size());
    }

    /**
     * Test the getters and defaults of the specified {@code ContactSettings}.
     *
     * @param settings the settings to test (not {@code null}, unaffected)
     */
    private static void testContactSettingsDefaults(
            ConstContactSettings settings) {
        Assert.assertEquals(0f, settings.getCombinedFriction(), 0f);
        Assert.assertEquals(0f, settings.getCombinedRestitution(), 0f);
        Assert.assertEquals(1f, settings.getInvInertiaScale1(), 0f);
        Assert.assertEquals(1f, settings.getInvInertiaScale2(), 0f);
        Assert.assertEquals(1f, settings.getInvMassScale1(), 0f);
        Assert.assertEquals(1f, settings.getInvMassScale2(), 0f);
        Assert.assertFalse(settings.getIsSensor());
        TestUtils.assertEquals(0f, 0f, 0f,
                settings.getRelativeAngularSurfaceVelocity(), 0f);
        TestUtils.assertEquals(0f, 0f, 0f,
                settings.getRelativeLinearSurfaceVelocity(), 0f);
    }

    /**
     * Test the setters of the specified {@code ContactSettings}.
     *
     * @param settings the settings to test (not {@code null})
     */
    private static void testContactSettingsSetters(ContactSettings settings) {
        settings.setCombinedFriction(11f);
        settings.setCombinedRestitution(12f);
        settings.setInvInertiaScale1(13f);
        settings.setInvInertiaScale2(14f);
        settings.setInvMassScale1(15f);
        settings.setInvMassScale2(16f);
        settings.setIsSensor(true);
        settings.setRelativeAngularSurfaceVelocity(new Vec3(17f, 18f, 19f));
        settings.setRelativeLinearSurfaceVelocity(new Vec3(20f, 21f, 22f));

        Assert.assertEquals(11f, settings.getCombinedFriction(), 0f);
        Assert.assertEquals(12f, settings.getCombinedRestitution(), 0f);
        Assert.assertEquals(13f, settings.getInvInertiaScale1(), 0f);
        Assert.assertEquals(14f, settings.getInvInertiaScale2(), 0f);
        Assert.assertEquals(15f, settings.getInvMassScale1(), 0f);
        Assert.assertEquals(16f, settings.getInvMassScale2(), 0f);
        Assert.assertTrue(settings.getIsSensor());
        TestUtils.assertEquals(17f, 18f, 19f,
                settings.getRelativeAngularSurfaceVelocity(), 0f);
        TestUtils.assertEquals(20f, 21f, 22f,
                settings.getRelativeLinearSurfaceVelocity(), 0f);
    }

    /**
     * Test the getters and defaults of the specified
     * {@code FilteredContactListener}.
     *
     * @param listener the listener to test (not {@code null}, unaffected)
     */
    private static void testFilteredContactListenerDefaults(
            FilteredContactListener listener) {
        Assert.assertTrue(listener.hasAssignedNativeObject());
        Assert.assertTrue(listener.ownsNativeObject());

        Assert.assertNull(listener.getBodyFilter());
        Assert.assertEquals(EFilterMode.Both, listener.getBodyFilterMode());
        Assert.assertNull(listener.getBroadPhaseLayerFilter());
        Assert.assertEquals(
                EFilterMode.Both, listener.getBroadPhaseLayerFilterMode());
        Assert.assertTrue(listener.getEnableAdded());
        Assert.assertTrue(listener.getEnablePersisted());
        Assert.assertTrue(listener.getEnableRemoved());
        Assert.assertTrue(listener.getEnableValidate());
        Assert.assertNull(listener.getObjectLayerPairFilter());
    }

    /**
     * Test the setters of the specified {@code FilteredContactListener}.
     *
     * @param listener the listener to test (not {@code null}, modified)
     */
    private static void testFilteredContactListenerSetters(
            FilteredContactListener listener) {
        BodyFilter bodyFilter = new BodyFilter();
        listener.setBodyFilter(bodyFilter);
        listener.setBodyFilterMode(EFilterMode.Either);

        BroadPhaseLayerFilter bplFilter = new BroadPhaseLayerFilter();
        listener.setBroadPhaseLayerFilter(bplFilter);
        listener.setBroadPhaseLayerFilterMode(EFilterMode.Both);

        ObjectLayerPairFilterTable olpFilter
                = new ObjectLayerPairFilterTable(2);
        listener.setObjectLayerPairFilter(olpFilter);

        Assert.assertEquals(bodyFilter, listener.getBodyFilter());
        Assert.assertEquals(EFilterMode.Either, listener.getBodyFilterMode());
        Assert.assertEquals(bplFilter, listener.getBroadPhaseLayerFilter());
        Assert.assertEquals(
                EFilterMode.Both, listener.getBroadPhaseLayerFilterMode());
        Assert.assertEquals(olpFilter, listener.getObjectLayerPairFilter());

        listener.setEnableAdded(false);
        Assert.assertFalse(listener.getEnableAdded());

        listener.setEnablePersisted(false);
        Assert.assertFalse(listener.getEnablePersisted());

        listener.setEnableRemoved(false);
        Assert.assertFalse(listener.getEnableRemoved());

        listener.setEnableValidate(false);
        Assert.assertFalse(listener.getEnableValidate());

        TestUtils.testClose(olpFilter, bplFilter, bodyFilter);
    }

    /**
     * Test the getters and defaults of the specified {@code LinearCurve}.
     *
     * @param curve the curve to test (not {@code null}, unaffected)
     */
    private static void testLinearCurveDefaults(ConstLinearCurve curve) {
        Assert.assertTrue(curve.hasAssignedNativeObject());
        Assert.assertTrue(curve.ownsNativeObject());

        Assert.assertEquals(0, curve.countPoints());
        Assert.assertEquals(0f, curve.getMaxX(), 0f);
        Assert.assertEquals(0f, curve.getMinX(), 0f);
    }

    /**
     * Test the setters of the specified {@code LinearCurve}.
     *
     * @param curve the curve to test (not {@code null}, modified)
     */
    private static void testLinearCurveSetters(LinearCurve curve) {
        curve.addPoint(1f, 5f);
        curve.addPoint(0f, 10f);
        curve.sort();

        Assert.assertEquals(2, curve.countPoints());
        Assert.assertEquals(1f, curve.getMaxX(), 0f);
        Assert.assertEquals(0f, curve.getMinX(), 0f);
        Assert.assertEquals(0f, curve.getPointX(0), 0f);
        Assert.assertEquals(1f, curve.getPointX(1), 0f);
        Assert.assertEquals(10f, curve.getPointY(0), 0f);
        Assert.assertEquals(5f, curve.getPointY(1), 0f);
        Assert.assertEquals(7.5f, curve.getValue(0.5f), 0f);

        curve.clear();
        testLinearCurveDefaults(curve);
    }

    /**
     * Test the getters and defaults of the specified {@code MotionProperties}.
     *
     * @param props the properties to test (not {@code null}, unaffected)
     */
    private static void testMotionDefaults(ConstMotionProperties props) {
        Assert.assertTrue(props.hasAssignedNativeObject());
        Assert.assertTrue(props.ownsNativeObject());

        TestUtils.assertEquals(0f, 0f, 0f, props.getAccumulatedForce(), 0f);
        TestUtils.assertEquals(0f, 0f, 0f, props.getAccumulatedTorque(), 0f);
        Assert.assertEquals(EAllowedDofs.All, props.getAllowedDofs());
        Assert.assertFalse(props.getAllowSleeping());
        Assert.assertEquals(0f, props.getAngularDamping(), 0f);
        TestUtils.assertEquals(-1, -1, -1, 0, props.getAngularDofsMask());
        TestUtils.assertEquals(0f, 0f, 0f, props.getAngularVelocity(), 0f);
        Assert.assertEquals(0f, props.getGravityFactor(), 0f);
        Assert.assertEquals(0f, props.getInverseMassUnchecked(), 0f);
        Assert.assertEquals(0f, props.getLinearDamping(), 0f);
        TestUtils.assertEquals(0f, 0f, 0f, props.getLinearVelocity(), 0f);
        Assert.assertEquals(0f, props.getMaxAngularVelocity(), 0f);
        Assert.assertEquals(0f, props.getMaxLinearVelocity(), 0f);
        Assert.assertEquals(EMotionQuality.Discrete, props.getMotionQuality());
        Assert.assertEquals(0, props.getNumPositionStepsOverride());
        Assert.assertEquals(0, props.getNumVelocityStepsOverride());
    }

    /**
     * Test the setters of the specified {@code MotionProperties}.
     *
     * @param props the properties to test (not {@code null}, modified)
     */
    private static void testMotionSetters(MotionProperties props) {
        props.setAngularDamping(0.01f);
        Assert.assertEquals(0.01f, props.getAngularDamping(), 0f);

        props.setMaxAngularVelocity(10f);
        Assert.assertEquals(10f, props.getMaxAngularVelocity(), 0f);

        props.setAngularVelocity(new Vec3(0.02f, 0.03f, 0.04f));
        TestUtils.assertEquals(
                0.02f, 0.03f, 0.04f, props.getAngularVelocity(), 0f);

        props.setGravityFactor(0.05f);
        Assert.assertEquals(0.05f, props.getGravityFactor(), 0f);

        props.setLinearDamping(0.06f);
        Assert.assertEquals(0.06f, props.getLinearDamping(), 0f);

        props.setMaxLinearVelocity(11f);
        Assert.assertEquals(11f, props.getMaxLinearVelocity(), 0f);

        props.setLinearVelocity(new Vec3(0.07f, 0.08f, 0.09f));
        TestUtils.assertEquals(
                0.07f, 0.08f, 0.09f, props.getLinearVelocity(), 0f);

        props.setNumPositionStepsOverride(12);
        Assert.assertEquals(12, props.getNumPositionStepsOverride());

        props.setNumVelocityStepsOverride(13);
        Assert.assertEquals(13, props.getNumVelocityStepsOverride());
    }

    /**
     * Test the getters and defaults of the specified {@code MassProperties}.
     *
     * @param props the properties to test (not {@code null}, unaffected)
     */
    private static void testMpDefaults(ConstMassProperties props) {
        Assert.assertTrue(props.hasAssignedNativeObject());
        Assert.assertEquals(0f, props.getMass(), 0f);

        Mat44 zero = Mat44.sZero();
        Mat44 actual = props.getInertia();
        Assert.assertTrue(actual.isEqual(zero));
        TestUtils.testClose(actual, zero);
    }

    /**
     * Test the setters of the specified {@code MassProperties}.
     *
     * @param props the properties to test (not {@code null}, modified)
     */
    private static void testMpSetters(MassProperties props) {
        props.setMass(2f);
        Assert.assertEquals(2f, props.getMass(), 0f);

        Mat44 inertia = new Mat44();
        inertia.setElement(0, 0, 2f);
        props.setInertia(inertia);
        Mat44 actual = props.getInertia();
        Assert.assertTrue(actual.isEqual(inertia));
        TestUtils.testClose(actual, inertia);
    }

    /**
     * Test the getters and defaults of the specified {@code Parameters}.
     *
     * @param params the parameters to test (not {@code null}, unaffected)
     */
    private static void testParametersDefaults(Parameters params) {
        Assert.assertTrue(params.hasAssignedNativeObject());
        Assert.assertTrue(params.ownsNativeObject());

        Assert.assertTrue(params.getAsyncAcd());
        Assert.assertFalse(params.isDebugOutputEnabled());
        Assert.assertEquals(FillMode.FloodFill, params.getFillMode());
        Assert.assertFalse(params.getFindBestPlane());
        Assert.assertEquals(64, params.getMaxConvexHulls());
        Assert.assertEquals(64, params.getMaxNumVerticesPerCh());
        Assert.assertEquals(10, params.getMaxRecursionDepth());
        Assert.assertEquals(2, params.getMinEdgeLength());
        Assert.assertEquals(
                1., params.getMinimumVolumePercentErrorAllowed(), 0.);
        Assert.assertEquals(400_000, params.getResolution());
        Assert.assertTrue(params.getShrinkWrap());
    }

    /**
     * Test the setters of the specified {@code Parameters}.
     *
     * @param params the parameters to test (not {@code null}, modified)
     */
    private static void testParametersSetters(Parameters params) {
        params.setAsyncAcd(false);
        params.setDebugOutputEnabled(true);
        params.setFillMode(FillMode.RaycastFill);
        params.setFindBestPlane(true);
        params.setMaxConvexHulls(123);
        params.setMaxNumVerticesPerCh(67);
        params.setMaxRecursionDepth(8);
        params.setMinEdgeLength(9);
        params.setMinimumVolumePercentErrorAllowed(12.);
        params.setResolution(345_678);
        params.setShrinkWrap(false);

        Assert.assertFalse(params.getAsyncAcd());
        Assert.assertTrue(params.isDebugOutputEnabled());
        Assert.assertEquals(FillMode.RaycastFill, params.getFillMode());
        Assert.assertTrue(params.getFindBestPlane());
        Assert.assertEquals(123, params.getMaxConvexHulls());
        Assert.assertEquals(67, params.getMaxNumVerticesPerCh());
        Assert.assertEquals(8, params.getMaxRecursionDepth());
        Assert.assertEquals(9, params.getMinEdgeLength());
        Assert.assertEquals(
                12., params.getMinimumVolumePercentErrorAllowed(), 0.);
        Assert.assertEquals(345_678, params.getResolution());
        Assert.assertFalse(params.getShrinkWrap());
    }

    /**
     * Test the getters and defaults of the specified {@code SkinWeight}.
     *
     * @param weight the weight to test (not {@code null}, unaffected)
     */
    private static void testSkinWeightDefaults(SkinWeight weight) {
        Assert.assertTrue(weight.hasAssignedNativeObject());
        Assert.assertTrue(weight.ownsNativeObject());

        Assert.assertEquals(0, weight.getInvBindIndex());
        Assert.assertEquals(0., weight.getWeight(), 0.);
    }

    /**
     * Test the getters and defaults of the specified {@code Sphere}.
     *
     * @param ss the object to test (not {@code null}, unaffected)
     */
    private static void testSphereDefaults(ConstSphere ss) {
        TestUtils.assertEquals(0f, 0f, 0f, ss.getCenter(), 0f);
        Assert.assertEquals(0f, ss.getRadius(), 0f);
    }

    /**
     * Test the getters and defaults of the specified {@code SpringSettings}.
     *
     * @param ss the settings to test (not {@code null}, unaffected)
     */
    private static void testSpringSettingsDefaults(ConstSpringSettings ss) {
        Assert.assertNull(ss.getConstraint());
        Assert.assertNull(ss.getConstraintSettings());
        Assert.assertEquals(0f, ss.getDamping(), 0f);
        Assert.assertEquals(0f, ss.getFrequency(), 0f);
        Assert.assertEquals(ESpringMode.FrequencyAndDamping, ss.getMode());
        Assert.assertEquals(0f, ss.getStiffness(), 0f);
        Assert.assertFalse(ss.hasStiffness());
    }

    /**
     * Test the setters of the specified {@code SpringSettings}.
     *
     * @param ss the settings to test (not {@code null}, modified)
     */
    private static void testSpringSettingsSetters(SpringSettings ss) {
        ss.setFrequency(2f);
        Assert.assertEquals(2f, ss.getFrequency(), 0f);

        ss.setDamping(1f);
        ss.setMode(ESpringMode.StiffnessAndDamping);
        ss.setStiffness(3f);

        Assert.assertEquals(1f, ss.getDamping(), 0f);
        Assert.assertEquals(3f, ss.getFrequency(), 0f);
        Assert.assertEquals(ESpringMode.StiffnessAndDamping, ss.getMode());
        Assert.assertEquals(3f, ss.getStiffness(), 0f);
        Assert.assertTrue(ss.hasStiffness());
    }
}
