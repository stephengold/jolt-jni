# Release log for the Jolt-JNI project

## Version 8.1.0 released on 27 December 2026

+ Added classes:
  + `EShapeColor`
  + `ESoftBodyConstraintColor`
  + `SolvedContactManifold`

+ Added interfaces:
  + `ConstBodyManagerDrawSettings`
  + `ConstSolvedContactManifold`

+ Added constructors:
  + copy constructor for `CollisionEstimationResult`
  + 3 more for `SubShapeIdPair`
  + 2 more for `Vec4`

+ Added public methods:
  + 48 methods added to `BodyManagerDrawSettings`
  + 18 methods added to `CollisionEstimationResult`
  + `ContactSettings.getReportContactSolved()`
  + `ContactSettings.setReportContactSolved()`
  + `MyString.removeSuffix()`
  + `SubShapeIdPair.set()`
  + 2 more signatures for `Vec4.set()`

+ Updated the Jolt-Physics sources/assets to 718e93a (sg261222). This changed
  the snapshot file format.
+ Updated the Android Gradle plugin to v9.5.3 .
+ Began using the Vulkan v1.4.370.0 headers when building native libraries.
+ Began building MacOSX_ARM64 natives using Xcode v27.2.0

## Version 8.0.0 released on 20 November 2026

+ API changes:
  + Removed the copy constructor and `set()` method from `MotionProperties`.
  + Each element of a `PhysicsMaterialList` is actually
    a `PhysicsMaterialRefC`, not a `PhysicsMaterialRef`.

+ Added the `EBuildQuality` enum and the `TriangleList` class.

+ Added constructors:
  + copy constructor for `IndexedTriangle`
  + construct a `VertexList` with a specific capacity
  + 3 constructors for `ConvexHullShapeSettings`
  + 2 constructors for `MeshShapeSettings`
+ Combined and generalized the `ShapeList` constructors.
+ Added interfaces:
  + `ConstConvexHullShapeSettings`
  + `ConstHeightFieldShapeSettings`
  + `ConstMeshShapeSettings`
  + `FiveConsumer`
  + `TriConsumer`

+ Added public methods:
  + 22 methods added to `HeightFieldShapeSettings`
  + 8 methods added to `MeshShapeSettings`
  + 7 methods added to `VertexList`
  + `IndexedTriangle.set()`
  + `JphMath.clamp()`
  + `Vec3.flipSign()`
  + `Vec3.flipSignInPlace()`
  + `Vec3.setComponent()`
  + `Vec3.sMax()`
  + `Vec3.sMin()`

+ Extended `ShapeSettingsRefC` so it implements `ConstShapeSettings`.
+ Caused `MotionProperties` to extend `NonCopyable`.

+ Updated Jolt-Physics sources/assets to b761456 (sg261119).
+ Updated the Android Gradle plugin to v9.5.1 .
+ Began using the Vulkan v1.4.363.1 headers when building native libraries.


## Version 7.0.0 released on 26 October 2026

+ Made API changes in `MiscUtil.estimateCollisionResponse()`.
+ Stopped publishing native libraries for the Linux_ARM32hf platform.

+ Bugfix:  logic error in `ObjectVsBroadPhaseLayerFilterTable` (issue #55)

+ Added classes and interfaces:
  + class `BroadPhaseLayerInterfaceMask`
  + class `IntPair`
  + class `ObjectVsBroadPhaseLayerFilterMask`
  + interface `ConstPart`
  + interface `ConstRagdollSettings`
+ Converted `ObjectVsBroadPhaseLayerFilter` from an abstract class
  to a concrete one.

+ Added public methods:
  + 23 methods in `BodyInterface`
  + `BroadPhaseLayerInterfaceTable.setBroadPhaseLayerName()`
  + `CapsuleShapeSettings.isSphere()`
  + `CapsuleShapeSettings.isValid()`
  + `ConstBroadPhaseLayerInterface.getBroadPhaseLayerName()`
  + `Jolt.implementsProfiling()`
  + `Jolt.objectLayerBits()`
  + `ObjectVsBroadPhaseLayerFilterTable.getNumBroadPhaseLayers()`
  + `TaperedCapsuleShapeSettings.isSphere()`
  + `TaperedCapsuleShapeSettings.isValid()`

+ Updated the Jolt-Physics sourcecode and assets to f8ff0f2 (sg261025).
+ Updated the OSHI library to v7.7.2 .


## Version 6.2.0 released on 14 October 2026

+ Bugfix:  incorrect records in "module-info.class" cause modular builds to fail

+ Added chaining to 10 public setters in `PhysicsSystem`.

+ Added Visual C++ options for more-optimal builds.
+ Updated the Jolt-Physics sourcecode and assets to a4b24c3 (sg261013).
+ Updated the Android Gradle plugin to v9.4.1 .
+ Began using Vulkan v1.4.363.0 headers when building native libraries.
+ Updated the OSHI library to v7.7.1 .


## Version 6.1.1 released on 21 September 2026

Bugfix:  Linux natives fail to load on some systems because they were
accidentally built with Clang v21.1.8


## Version 6.1.0 released on 21 September 2026

+ Bugfix:  logic error in `Plane.set(ConstPlane)` (pull request #53)

+ Added public methods and constructors:
  + 347 alternative signatures for methods and constructors, intended to reduce
    the need for short-lived `Vec3` and similar objects (pull request #52)
  + `BoxShape` constructor that takes doubles (for convenience of Clojure apps)
  + `PhysicsScene.getConstraints()`
  + `PhysicsScene.getNumBodies()`
  + `PhysicsScene.getNumConstraints()`
  + `PhysicsScene.getNumSoftBodies()`
+ Added the `ConnectedConstraint` class.
+ Added interfaces `ConstConnectedConstraint` and `ConstPhysicsScene`.
+ Added the public constant `PhysicsScene.cFixedToWorld`.

+ Updated Jolt-Physics sources/assets to 71de1ae (sg260915).
+ Began building native libraries with Vulkan v1.4.357.1 headers.
+ Updated the Android NDK to r30.
+ Updated the OSHI library to v7.6.1 .


## Version 6.0.2 released on 13 August 2026 (Linux_ARM64 only)

Bugfix:  `SIGILL` on `Linux_ARM64` platforms
that lack the SHA-3 CPU feature (issue #50)

## Version 6.0.0 released on 28 July 2026

+ API changes:
  + Removed `ConstPhysicsSettings.getDeterministicSimulation()`.
  + Removed `CharacterVirtualSettings.setHitReductionCosMaxAngle(int)`.
  + Removed `CharacterVirtualSettingsRef.setHitReductionCosMaxAngle(int)`.
  + Removed `PhysicsSettings.setDeterministicSimulation()`.

+ Updated the Gradle build tool to v9.6.1 .
  This affects some of the build procedures.
  Also, JDK 17 or higher is now required to build.
+ Enabled cross-platform determinism on all platforms
  except `Linux64_fma` and `Windows64_avx2`.
+ Added support for the `Windows_ARM64` platform
  and began publishing pre-built native libraries for it.

+ Added 6 public methods:
  + `CollideShapeSettings.setInternalEdgeRemovalVertexToleranceSq()`
  + `ConstCollideShapeSettings.getInteralEdgeRemovealVertexToleranceSq()`
  + `ConstPhysicsSettings.getInternalEdgeRemovalVertexToleranceSq()`
  + `Jolt.implementsCrossPlatformDeterminism()`
  + `Jolt.installTraceAssertCallback()`
  + `PhysicsSettings.setInternalEdgeRemovalVertexToleranceSq()`

+ Added 3 public constants:
  + `HeightfieldShapeConstants.cMaxBitsPerSample`
  + `PhysicsSettings.cCapsuleProjectionSlop`
  + `PhysicsSettings.cDefaultInternalEdgeRemovalVertexToleranceSq`

+ Updated Jolt-Physics sources/assets to 16960dd (sg260728).
+ Began using the Vulkan v1.4.357.0 headers when building native libraries.
+ Updated the OSHI library to v7.4.2 .


## Version 5.2.0 released on 6 July 2026

+ API changes (oops! my bad):
  + Removed the `Impulse` class and `CollisionEstimationResult.getImpulses()`.
  + Added `CollisionEstimationResult.getContactImpulses()`.

+ Bugfix:  logic error in `CharacterVirtualSettings.getMaxNumHits()`

+ Began supporting the Android_RISCV64 platform.
+ Added corrected signatures for
  `CharacterVirtualSettings.setHitReductionCosMaxAngle()` and
  `CharacterVirtualSettingsRef.setHitReductionCosMaxAngle()` and
  deprecated the pre-existing signatures.
+ Began allowing removal of the contact listener from a `CharacterVirtual`.
+ Added interfaces:
  + `ConstCollideSettingsBase`
  + `ConstCollideShapeSettings`
  + `ConstRayCastSettings`
  + `ConstShapeCastSettings`
+ Added a no-argument constructor for the `PhysicsMaterialRefC` class.
+ Added public methods:
  + `BodyIdVector.data()`
  + `BodyIdVector.reserve()`
  + `PhysicsSystem.cMaxContactConstraintsLimit()`
  + `RagdollSettings.calculateConstraintPriorities()`
  + `RagdollSettingsRef.calculateConstraintPriorities()`
  + `RandomNumberEngine.max()`
  + `RandomNumberEngine.min()`
  + `RandomNumberEngine.nextUnsigned()`
  + `ShapeCastSettings.getExtraConvexRadius()`
  + `ShapeCastSettings.setExtraConvexRadius()`
  + `SliderConstraintSettings.setMotorSettings()`
  + `SliderConstraintSettings.setLimitsSpringSettings()`
+ Added 2 float constants to the `PhysicsSettings` class:
  + `cDefaultCollisionTolerance`
  + `cDefaultPenetrationTolerance`

+ Added null checks to `targetVa()` methods.
+ Updated the Jolt-Physics source and assets to sg260703 (=765845d).
+ Began using GCC v11 to build for the Linux_ARM32hf platform.
+ Began using Xcode v26.6.0 to build for macOS platforms.
+ Updated the OSHI library to v7.3.2 .


## Version 5.1.0 released on 1 June 2026

+ Bugfix:  logic error in `VehicleTransmissionSettings.setClutchReleaseTime()`
+ Bugfix:  unsatisfied link in `RackAndPinionConstraintSettings`

+ Added `set()` copying methods to 83 classes.
+ Added 5 read-only interfaces:
  + `ConstMotorcycleControllerSettings`
  + `ConstTrackedVehicleControllerSettings`
  + `ConstVehicleDifferentialSettings`
  + `ConstVehicleTrackSettings`
  + `ConstWheeledVehicleControllerSettings`
+ Added getters and setters for 6 attributes of the
  `MotorcycleControllerSettings` class.
+ Added accessors for 3 attributes of the `VehicleCollisionTester` class.
+ Added `isEqual()` methods to 5 classes.
+ Added 3 public setters to the `VehicleTrackSettings` class.
+ Added copy constructors for the `CollisionGroup` and
  `IndexedTriangleNoMaterial` classes.
+ Added accessors for the `mLeftRightSplit` attribute of
  `VehicleDifferentialSettings` objects.
+ Added getters for the engine and transmission of
  `TrackedVehicleControllerSettings` objects.
+ Added accessors for the slip ratio of a `WheeledVehicleControllerSettings`.
+ Added the `getRotationAngle()` method to the `QuatArg` interface.
+ Added constant values `cBroadPhaseLayerInvalid` and `cObjectLayerInvalid`
  to the `Jolt` class.
+ Overrode various `equals()`, `hashCode()`, and `toString()` methods.

+ Updated the Jolt-Physics source and assets to sg260518 (=153fd6f).
+ Began building with Vulkan SDK v1.4.350 and Xcode v26.5.0 .
+ Updated the OSHI library to v7.2.1 .


## Version 5.0.0 released on 20 May 2026

+ API changes:
  + Deleted 2 deprecated public methods:
    + `BodyCreationSettings.getNumPositionStepsOverride()`
    + `BodyCreationSettings.getNumVelocityStepsOverride()`
  + Renamed 2 interfaces and 2 classes:
    + `ConstContact` -> `ConstCharacterContact`
    + `ConstContactKey` -> `ConstCharacterContactKey`
    + `Contact` -> `CharacterContact`
    + `ContactKey` -> `CharacterContactKey`
  + Various `CharacterContactListener` callbacks now receive a complete
    `CharacterContact` or `CharacterContactSettings`
    in place of fine-grained parameters.

+ Added a utility class `NativeLibraryLoader` (PR #47)
+ Added copy constructors to 6 soft-body classes:
  + `Edge`
  + `Face`
  + `SoftBodyVertex`
  + `Vertex`
  + `VertexAttributes`
  + `Volume`
+ Added new methods:
  + `CharacterBase.setSupportingVolume()`
  + `CharacterRef.setSupportingVolume()`
  + `CharacterVirtualRef.setSupportingVolume()`
  + `ConstCharacterBase.getSupportingVolume()`
  + `ConstCharacterContact.getIsBackFacingContact()`
  + `ConstSoftBodyVertex.getPreviousPosition()`
  + `SoftBodyVertex.setHasContact()`
  + `SoftBodyVertex.setPreviousPosition()`
+ Overrode 4 existing public methods:
  + `Face.toString()`
  + `Plane.equals()`
  + `Plane.hashCode()`
  + `Vertex.toString()`

+ Began building Windows native libraries using Visual Studio 2026
  (instead of Visual Studio 2022).
+ Began building Linux_ARM64 native libraries using GCC v11.4 (instead of v10).
+ Began compiling Linux and Windows native libraries with v1.4.350.0
  Vulkan header files (instead of v1.4.341.1).
+ Recompiled the compute shaders using Vulkan SDK v1.4.350.0
  (instead of v1.4.341.1).
+ Updated the Jolt-Physics source and assets to sg260506 (=cd591a9).


## Version 4.3.0 released on 8 May 2026

+ Bugfixes:
  + unsatisfied link during `BodyIdVector.createCopy()`
  + unsatisfied link during `Character.getCharacterSettings()`
  + assertion failure during `Contact.getCharacterB()`
  + `Mat44.setElement()` and `RMat44.setElement()` are ineffective (PR #46)

+ Added classes and interfaces:
  + `ConstJointState`
  + `ConstSkeletonPose`
  + `ConstVehicleTransmissionSettings`
  + `ContactSet`

+ Added methods:
  + `Body.applyBodyCreationSettings()`
  + `Body.applySoftBodyCreationSettings()`
  + `ConstBodyCreationSettings.isEqual()`
  + `ConstCollisionGroup.isEqual()`
  + `ConstMathProperties.isEqual()`
  + `ContactKey.toString()`
  + `CustomLoader.newLoader()`
  + `JointState.set()`
  + `JphMath.sqrt()`
  + `Ragdoll.driveToPoseUsingMotors()`
  + `Ragdoll.getConstraint()`
  + `RagdollRef.driveToPoseUsingMotors()`
  + `RagdollRef.getConstraint()`
  + `RagdollSettings.getConstraintIndexForBodyIndex()`
  + `RagdollSettingsRef.getConstraintIndexForBodyIndex()`
  + `StateRecorder.read(ContactSet)`
  + `StateRecorder.write(ContactSet)`
  + `Vec3Arg.copyTo()` [2 additional signatures]
  + `VehicleEngineSettings.restoreBinaryState()`
  + `VehicleEngineSettings.saveBinaryState()`
  + `VehicleTransmissionSettings.restoreBinaryState()`
  + `VehicleTransmissionSettings.saveBinaryState()`

+ Publicized a `PhysicsMaterial` constructor.
+ Updated the Jolt-Physics source and assets to sg260504 (=4b2f349).
+ Updated the OSHI library to v7.1.0 .


## Version 4.2.0 released on 3 May 2026

+ Added methods:
  + `ConstWheelSettingsWv.getAngularDamping()`
  + `ConstWheelSettingsWv.getInertia()`
  + `WheelSettingsWv.setAngularDamping()`
  + `WheelSettingsWv.setInertia()`
  + `WheelSettingsWvRef.setAngularDamping()`
  + `WheelSettingsWvRef.setInertia()`

+ Began including Metal compute servers in macOS natives.
+ Began building macOS natives using Xcode v26.4.1 .
+ Updated the Jolt-Physics source and assets to sg260430 (=04587a3).
+ Updated the OSHI library to v7.0.0 .

## Version 4.1.0 released on 21 April 2026

+ Bugfix:  injudicious uses of `int` in glue code
+ Added class `ContactKey` and interface `ConstContactKey`.
+ Added methods:
  + `ConstFloat3.copyTo()`
  + `ConstHairSettings.putEdgeIndices()`
  + `ConvexHullShapeSettings.transformPoints()`
  + `Hair.putRenderPositionsWorld()`
  + `Mat44Arg.multiply3x4(ConstFloat3)`
  + `Op.star(Mat44, ConstFloat3)`
  + `SVertex(Vec3Arg, float)`
  + `Vec3.swizzleInPlace()`
+ Added constant `Jolt.cInvalidCharacterId`.
+ Permitted passing arrays with null elements to 5 `StreamInWrapper` methods.

+ Updated the Jolt-Physics source and assets to sg260420 (=dd4df01).
+ Updated the OSHI library to v6.11.1 .


## Version 4.0.1 released on 8 April 2026

Bugfix:  `storeRef` not updated after `getShapeUpdate(ShapeRefC)` calls


## Version 4.0.0 released on 7 April 2026

+ API changes:
  + Moved 32 public utility methods out of the `Jolt` class.
    The `JPH_PI` numeric constant and 11 math functions were moved to the new
    `JphMath` class.  Meanwhile, 21 seldom-used utility methods were moved
    to the new `MiscUtil` class.
  + Altered the counted-reference classes (those derived from `Ref`). Each
    reference now caches its target object, and all `getPtr()` methods now
    return either a pre-existing object or `null`. The motivation was to avoid
    creating duplicate JVM objects that refer to the same native object,
    which can lead to non-intuitive behavior. This change especially impacts
    applications that invoke `close()` on physics objects.
  + Altered `ShapeRefCArray.get()` to return a copy of the array element
    instead of an alias.
  + Altered the semantics of `VehicleConstraint.getController()` and
    `VehicleConstraintRef.getController()` to return a pre-existing object.
    Again, the motivation was to avoid creating duplicate JVM objects
    that refer to the same native object
  + Altered the `BcsResult` and `SbcsResult` classes to more closely match
    the underlying native types (`BCSResult` and `SBCSResult`).  This change
    affected the return types of both `get()` methods.
  + Converted 3 concrete classes to abstract ones:  `CharacterBaseSettings`,
    `ContactListener`, and `SoftBodyContactListener`.
  + Renamed the `StreamInWrapper.readBytes()` method to `readFloat3Array()`.
  + Corrected the return type of the `ComputeQueue.toRef()` method.

+ Bugfixes:
  + missing support for empty counted references in many places
  + unsatisfied link `CharacterVirtualRefC.copy()`
  + memory leak in `ObjectStreamIn`

+ Added classes and interfaces:
  + `ConstLinearCurve`
  + `ConstVehicleEngineSettings`
  + `LinearCurve`
  + `SimpleTireMaxImpulseCallback`

+ Added methods:
  + `ConstCharacterBase.getPhysicsSystem()`
  + `ConstWheelSettingsWv.getLateralFriction()`
  + `ConstWheelSettingsWv.getLongitudinalFriction()`
  + `TireMaxImpulseCallback.calculate()`
  + `WheelSettingsWv.setLateralFriction()`
  + `WheelSettingsWv.setLongitudinalFriction()`
  + `WheelSettingsWvRef.setLateralFriction()`
  + `WheelSettingsWvRef.setLongitudinalFriction()`
  + `VehicleEngineSettings.getNormalizedTorque()`
  + `VehicleEngineSettings.setNormalizedTorque()`

+ Added chaining to 21 public methods.


## Version 3.10.0 released on 28 March 2026

+ Added the `ConstExtendedUpdateSettings` interface.
+ Add the abstract `TireMaxImpulseCallback` class and `Tmic` helper class.
+ Added the `CustomTireMaxImpulseCallback` class.
+ Add the `setTireMaxImpulseCallback()` method
  to the `WheeledVehicleController` class. (issue #42)
+ Added chaining to 10 public methods in `CompoundShapeSettings`
  and `ExtendedUpdateSettings`.
+ Updated the Jolt-Physics source and assets to sg260326 (=3548a30).


## Version 3.9.0 released on 9 March 2026

+ Bugfix:  use-after-free in `BodyLockMultiRead`
  and `BodyLockMultiWrite` (issue #41)

+ Added interface `ConstBodyIdArray`.

+ Added constructors:
  + `BodyLockMultiRead(ConstBodyLockInterface, ConstBodyIdArray)`
  + `BodyLockMultiWrite(ConstBodyLockInterface, ConstBodyIdArray)`

+ Added methods:
  + `BodyInterface.activateBodies()`
  + `BodyInterface.deactivateBodies()`
  + `BodyLockMultiBase.getBodyIdArray()`


## Version 3.8.0 released on 3 March 2026

+ Bugfixes:
  + Android crashes due to detaching threads with non-empty Java stacks
  + no implementation for `TransformedAaBox.free()`

+ Added Vulkan compute for Android platforms.
+ Added method `Jolt.installAndroidTraceCallback()`
+ Bumped the Android targetSdk and compileSdk levels to 35 and 36, respectively.

+ Improved many runtime checks.
+ Updated the OSHI library to v6.10.0 .


## Version 3.7.0 released on 23 February 2026

+ Bugfix:  missing `TRACE_NEW` in `BodyInterface_getTransformedShape`
  (issue #37)

+ Added classes:
  + `BatchBodyInterface`
  + `RMat44Array`
  + `ShapeRefCArray`
  + `TransformedShapeArray`

+ Added method `Mat44Array.length()`.
+ Added runtime checks to `Mat44Array`.
+ Updated the Jolt-Physics source and assets to sg260221 (=f8a329a).


## Version 3.6.0 released on 11 February 2026

+ Bugfixes:
  + unsatisfied link for `Geometry.create(long)`
  + logic error in the `Jolt.implementsDeterminismLog()` method
  + premature garbage collection of wrapped streams

+ Added support for hair simulation.
+ Added support for offloading computation to GPUs.
+ Added Vulkan compute to Linux/Windows x86_64 platforms using v1.4.341.1
  of the Vulkan SDK.

+ Added classes:
  + `Batch` (for debug rendering)
  + `ComputeQueue`
  + `ComputeQueueRef`
  + `ComputeQueueResult`
  + `ComputeSystem`
  + `ComputeSystemRef`
  + `ComputeSystemResult`
  + `CustomLoader` (for shaders)
  + `DrawSettings` (for hair)
  + `ERenderStrandColor` enum
  + `Float4`
  + `Gradient`
  + `Hair`
  + `HairMaterial`
  + `HairSettings`
  + `HairSettingsRef`
  + `HairShaders`
  + `HairShadersRef`
  + `HairSkinWeight`
  + `Loader` (for shaders)
  + `RStrand`
  + `SStrand`
  + `SStrandList`
  + `SVertex`
  + `SVertexList`

+ Added interfaces:
  + `ConstDrawSettings`
  + `ConstFloat3`
  + `ConstFloat4`
  + `ConstGradient`
  + `ConstHairMaterial`
  + `ConstHairSettings`
  + `ConstPhysicsSystem`
  + `ConstRStrand`
  + `ConstSStrand`
  + `ConstSVertex`

+ Added public methods:
  + `Body.getMotionPropertiesUnchecked()`
  + `ConstFloat3.x()`
  + `ConstFloat3.y()`
  + `ConstFloat3.z()`
  + `ConstIndexedTriangleNoMaterial.put()`
  + `ConvexHullShapeSettings.addPoint()`
  + `ConvexHullShapeSettings.copyPoint()`
  + `ConvexHullShapeSettings.copyPoints()`
  + `ConvexHullShapeSettings.setPoint()`
  + `DebugRenderer.createTriangleBatch()`
  + `Float3.set(FloatBuffer)`
  + `Jolt.getAssertCallback()`
  + `Jolt.installAssertCallback()`
  + `Jolt.installCrashAssertCallback()`
  + `Jolt.installIgnoreAssertCallback()`
  + `Jolt.loadResourceAsBytes()`
  + `Jolt.newDirectLongBuffer()`
  + `Jolt.registerHair()`
  + `ObjectStreamIn.sReadObject(StringStream, HairSettingsRef)`
  + `Ragdoll.addLinearVelocity()` (2 methods)
  + `RagdollRef.addLinearVelocity()` (2 methods)
  + `StreamInWrapper.readBytes(Float3)`
  + `StreamInWrapper.readIndexedTriangles()`
  + `StreamInWrapper.readMatrices()`
  + `StreamInWrapper.readSkinWeights()`
  + `StreamInWrapper.readVec3()`

+ Added public constructors:
  + `Float3(FloatBuffer, int)`
  + `Geometry(Batch, ConstAaBox)`
  + `Vec3(FloatBuffer int)`

+ Refined the return type of `Geometry.toRef()`.
+ Added `HairSettings` support to `ObjectStreamIn.sReadObject(String, Ref)`,
  `ObjectStreamOut.sWriteObject(String, EStreamType, ConstJoltPhysicsObject)`,
  and `sWriteObject(StringStream, EStreamType, ConstJoltPhysicsObject)`.
+ Added a run-time check for illegal state in `Body.setMotionType()`.
+ Updated the Jolt-Physics source and assets to sg260209 (=49f60cb).
+ Updated the OSHI library to v6.9.3 .


## Version 3.5.2 released on 7 January 2026

+ Bugfix:  logic error in `Body.applyBuoyancyImpulse()` (issue #31)
+ Updated the Checkstyle tool to v13, requiring JDK 21+ to build.


## Version 3.5.1 released on 28 December 2025

+ Bugfixes:
  + race condition in `JoltPhysicsObject.startCleaner()`
  + `Jolt.listClasses()` depends on the local character set
+ Altered the half-extent constraints for `BoxShape` and `BoxShapeSettings`.
+ Updated the Jolt-Physics source and assets to v5.5.0 (=23dadd0e).
+ Updated the OSHI library to v6.9.2 .


## Version 3.5.0 released on 28 October 2025

+ Bugfixes:
  + unsafe stack reference in `TransformedShape.getShapeScale()`
  + method name inconsistency in `BodyCreationSettings` (issue #29)
  + invalid mark in `ConvexShape.getSubmergedVolume()` (issue #30)

+ Additions:
  + alternate signature for `ConstBody.getShape()`
  + `ConstCharacterBase.getShape()`
  + `ConstMotorSettings` interface
  + `ConstVehicleConstraint.getWheel()`
  + `ConstVehicleConstraint.getWheelPositionAndRotation()`

+ Generalized 4 `MeshShapeSettings` constructors.
+ Handled more cases in `ObjectStreamIn.sReadObject()` .
+ Publicize the 2-argument constructor for `Body` .
+ Updated the Jolt-Physics source and assets to sg251012 (=1e38fc6).
+ Updated the Android NDK to r29.


## Version 3.4.0 released on 30 September 2025

With this release, Jolt JNI began creating an internal counted reference
for/to every refcounted object.
Every `RefTarget` is now a co-owner of its assigned native object.
This prevents such assigned objects being unintentionally freed
and greatly simplifies memory management.

+ Bugfixes:
  + logic errors rendering `Support.getSupportBulk()` unusable
  + memory leaks in the copy constructors
    of `CollideShapeSettings` and `MotorSettings`
  + `IndexedTriangleList.get()` returns an object without ownership info
  + `Shape.getMaterial()` returns a contained object

+ Added methods:
  + `BodyInterface.destroyBodies()` and `.removeBodies()` (see PR #27)
  + `Jolt.countDeletes()`
  + `Jolt.countNews()`
  + `Jolt.installCerrTraceCallback()`
  + `Jolt.installJavaTraceCallback()`
  + `SoftBodyCreationSettings.getFacesDoubleSided()`
  + `SoftBodyCreationSettings.setFacesDoubleSided()`
  + `Vec3Arg.copyTo(FloatBuffer, int)`

+ Updated the Jolt-Physics source and assets to v5.4.0 (=sg250927 / 036ea7b1)


## Version 3.3.0 released on 21 September 2025

+ Bugfixes:
  + 3 copy-paste errors in FilteredContactListener.cpp (issue #26)
  + `FilteredContactListener` contact removals ignore body-filter settings
  + `FilteredContactListener` ignores its "enable removed" setting
  + heap corruption after invoking `ConvexShape.getSupportFunction()`
  + `UnsatisfiedLinkError` in `CharacterBaseSettings`
+ Added the `ConstConvexShape` interface.
+ Added the `getRefCount()` method to the `ConstCharacterBase` interface and the
  `ConstCharacterBaseSettings` interface.
+ Added more `setLinearVelocity()` signatures for physics characters.


## Version 3.2.0 released on 20 September 2025

+ Added 3 classes for efficient/flexible contact listening:
  + `ContactListenerList`
  + `EFilterMode`
  + `FilteredContactListener`
+ Generalized 2 body-lock multi constructors to solve issue #25.
+ Added 4 methods to the `BodyInterface` class, for avoiding garbage:
  + `getAngularVelocity(int, Vec3)`
  + `getLinearVelocity(int, Vec3)`
  + `getPosition(int, RVec3)`
  + `getRotation(int, Quat)`
+ Added `getRefCount()` to the `ConstShape` interface.
+ Generalized 2 `PhysicsSystem` setters to accept `null` arguments.
+ Updated the Jolt-Physics sourcecode and assets to e594aad (=sg250918).
+ Updated the OSHI library to v6.9.0 .


## Version 3.1.0 released on 8 September 2025

+ Allow use of both `close()` and a cleaner thread in a single app.
+ Added interfaces:
  + `ConstVehicleCollisionTester`
  + `ConstVehicleController`
  + `ConstWheel`
+ Added public constructors and methods to the libraries.
+ Added run-time checks for the maximum number of jobs.


## Version 3.0.1 released on 31 August 2025

Bugfix:  many `CharacterRefC` and `CharacterVirtualRefC` methods crash the JVM


## Version 3.0.0 released on 30 August 2025

+ API changes:
  + Deleted the `ContactList` class.
  + Deleted the deprecated constructor of `StreamOutWrapper`.
  + Re-designed the API of `CharacterVsCharacterCollisionSimple`.
  + Renamed 2 public getters in the `PhysicsSystem` class:
    + `getOvbFilter()`
    + `getOvoFilter()`
  + Renamed the `EConstraintSpace.LocalToBodyCOM` enum value.
  + Overrode the `toRef()` method in `VehicleConstraintSettings`.
  + Changed the return type of `PhysicsMaterialResult.get()`.
  + Finalized the `BcsResult`, `ConstraintResult`, and `SbcsResult` classes.
  + Changed return types from concrete classes to interfaces:
    + `BcsResult.get()`
    + `BodyLockRead.getBody()`
    + `CompoundShape.getSubShape()`
    + `CompoundShape.getSubShapes()`
    + `ConvexHullBuilder.getFaces()`
    + `ConvexHullShape.getPlanes()`
    + `PathConstraint.getPath()`
    + `PathConstraintSettings.getPath()`
    + `PhysicsSystem.getBodyLockInterface()`
    + `PhysicsSystem.getBodyLockInterfaceNoLock()`
    + `PhysicsSystem.getBroadPhaseQuery()`
    + `PhysicsSystem.getNarrowPhaseQuery()`
    + `PhysicsSystem.getNarrowPhaseQueryNoLock()`
    + `SbcsResult.get()`
    + `SixDofConstraint.getLimitsSpringSettings()`
    + `SoftBodyMotionProperties.getFace()`
    + `SoftBodyMotionProperties.getFaces()`

+ Bugfixes:
  + `Body.setAngularVelocity()` sets the wrong velocity.
  + `DebugRenderer` invokes `close()` even if a cleaner is running.
  + Memory leak in the `SpringSettings` copy constructor.
  + Missing case in `VehicleControllerSettings.newSettings()`.
  + `Color.sGetDistinctColor()` doesn't produce distinctive colors.
  + `ShapeSettingsRef.getRtti()` crashes the JVM.

+ Added classes:
  + `BodyLockMultiBase`
  + `BodyLockMultiRead`
  + `BodyLockMultiWrite`
  + `CustomDebugRendererSimple`
  + `DebugRendererSimple`
  + `Geometry`
  + `GeometryRef`
  + `Lod`
  + `VehicleConstraintSettingsRef`

+ Added interfaces:
  + `ConstBodyLockInterface`
  + `ConstBodyLockInterfaceLocking`
  + `ConstBodyLockInterfaceNoLock`
  + `ConstBroadPhaseQuery`
  + `ConstChbFace`
  + `ConstLod`
  + `ConstNarrowPhaseQuery`
  + `ConstPathConstraintPath`
  + `ConstSubShape`
  + `ConstWheelSettingsWv`

+ Added many public methods and constructors to the libraries.
+ Added run-time checks.
+ Updated the Jolt-Physics sourcecode and assets to 4366713 (=sg250829).


## Version 2.2.0 released on 10 August 2025

+ Bugfixes:
  + JVM crash while trying to create an empty `BodyIdArray`
  + `UnsatisfiedLinkError` finalizing bulk add on Windows (issue #16)

+ New features:
  + `BodyIdArray`:  add a `length` field and a getter for it and 3 constructors
  + `BodyInterface`:  add 3 alternative signatures for methods
  + `BroadPhase`:  add 3 alternative signatures for methods
  + add the `ConstWheelSettingsTv` interface
  + `DistanceConstraintSettings`:  add alternative signatures for 2 setters
  + `PhysicsSettings`:  add accessors for `speculativeContactDistance` (PR #12)
  + `PhysicsSystem`: add chaining to the `init()` method
  + `QuatArg`, `RVec3Arg` and `Vec3Arg`:  add `copyTo()` methods
  + `SoftBodyCreationSettings`:  add an alternate signature for `setPosition()`
  + `SoftBodySharedSettings`:  add `putRodIndices()` methods
  + `Support`:  add `getConvexRadius()` and `getSupport()`
  + `VehicleConstraint`:  add 2 public getters

+ Build changes:
  + disable C++ runtime type information (RTTI) and C++ exceptions


## Version 2.1.0 released on 24 July 2025

+ Bugfixes:
  + `PhysicsSystem.getPhysicsSystem()` returns `null` after garbage collection
  + `PhysicsSystem.setBodyActivationListener()` doesn't accept a null argument

+ Added classes:
  + `AaBoxCast`
  + `CastShapeBodyCollector`
  + `CollisionEstimationResult`
  + `CustomCastShapeBodyCollector`
  + `Impulse`
  + `OfStream`
  + `RayInvDirection`
  + `SimCollideBodyVsBody`
  + `SimShapeFilter`
  + `TriangleConvexSupport`

+ Added interfaces:
  + `ConstIndexedTriangle`
  + `ConstIndexedTriangleNoMaterial`
  + `ConstTriangle`
  + `ConstVertexList`

+ Added many public methods and constructors to the libraries.
+ Made 4 customizable classes concrete.
+ Deprecated a `StreamOutWrapper` constructor.
+ Added runtime checks to prevent use of soft bodies in 2-body constraints.
+ Updated the Android NDK to r28c.


## Version 2.0.1 released on 30 June 2025

+ API changes:
  + Moved the `getVertexRadius()` and `setVertexRadius()` methods from
    `SoftBodySharedSettings` to `SoftBodyCreationSettings`
  + Made the `DecoratedShape` and `DecoratedShapeSettings` classes abstract.
  + Made various setters chainable.

+ Bugfixes:
  + `StringStream` doesn't handle NULs
  + race conditions in `BodyInterface`
  + logic error in the `PhysicsMaterialSimple` copy constructor
  + passing an empty collection to the `ConvexHullShapeSettings` constructor
    crashes the JVM
  + `UnsatisfiedLinkError` is thrown
  + `SIGSEGV` in `getMassProperties()` when the shape is `null`
  + `PhysicsSystem` never releases step listeners
  + the `Parameters` copy constructor doesn't copy `enableDebugOutput`

+ Added classes:
  + `AddConvexRadiusTab`
  + `BcsResult`
  + `ConstraintResult`
  + `EpaPenetrationDepth`
  + `GroupFilterResult`
  + `GroupFilterToIdMap`
  + `IdToGroupFilterMap`
  + `IdToMaterialMap`
  + `IdToShapeMap`
  + `IdToSharedSettingsMap`
  + `MaterialToIdMap`
  + `PathResult`
  + `PhysicsMaterialResult`
  + `PointConvexSupport`
  + `Result`
  + `RodBendTwist`
  + `RodStretchSphere`
  + `Rtti`
  + `SbcsResult`
  + `SettingsResult`
  + `ShapeToIdMap`
  + `SharedSettingsToIdMap`
  + `Temporaries`
  + `TransformedConvexObject`
  + `TransformedAaBox`
  + `TransformedSphere`

+ Added interfaces:
  + `ConstBoxShapeSettings`
  + `ConstEdge`
  + `ConstPhysicsSettings`
  + `ConstRodBendTwist`
  + `ConstRodStretchSphere`
  + `ConstSerializableObject`
  + `ConstSoftBodyManifold`
  + `ConstSphere`
  + `ConstSpringSettings`
  + `ConstVehicleAntiRollBar`
  + `ConstVehicleConstraintSettings`
  + `ConstVehicleControllerSettings`
  + `ConstVertex`
  + `ConstVolume`

+ Added many public methods and constructors to the libraries.
+ Updated the Jolt source code and assets to 2405ff1 (=sg250628).
+ Updated the OSHI library to v6.8.2 .


## Version 1.0.0 released on 18 May 2025

+ Add 5 public methods:
  + `SoftBodyCreationSettings.setUserData()`
  + `SoftBodyCreationSettings.getNumIterations()`
  + `SoftBodyCreationSettings.getUserData()`
  + `VertexAtrributes.setBendCompliance()`
  + `VertexAtrributes.setLraMaxDistanceMultiplier()`

+ Add chaining to 4 setters:
  + `SpringSettings.setDamping()`
  + `SpringSettings.setFrequency()`
  + `SpringSettings.setMode()`
  + `SpringSettings.setStiffness()`


## Version 0.9.10 released on 28 April 2025

+ API change:
  + remove the `MapObj2Bp` class (use `BroadPhaseLayerInterfaceTable` instead)

+ Bugfixes:
  + `Shape.copyDebugTriangles()` doesn't account for the center-of-mass
  + infinite recursion colliding triangle with triangle (JoltPhysics issue 1620)

+ Added 4 classes:
  + `BroadPhaseLayerInterfaceTable`
  + `ObjectLayerPairFilterTable`
  + `ObjectVsBroadPhaseLayerFilterTable`
  + `OrientedBox`

+ Added some public methods to the libraries.
+ Declared an open module that exports all packages.
+ Updated the Jolt source code and assets to 2dcab94 (=sg250427).
+ Updated the OSHI library to v6.8.1 .

## Version 0.9.9 released on 13 April 2025

+ API changes:
  + Began representing body IDs, character IDs, and sub-shape IDs
    using `int` primitives instead of objects.
  + Removed the `BodyId`, `CharacterId`, and `SubShapeId` classes.
  + Removed the `ConstBodyId` interface.
  + Moved the `sSetNextCharacterId()` method from `CharacterId` to `Jolt`.
  + Added chaining to 15 public setters in the `SoftBodyCreationSettings` class.
  + Altered the return types and/or semantics of 14 other methods:
    + `Body.getCollisionGroup()`
    + `Body.setCollisionGroup()`
    + `CollisionGroup.getGroupFilter()`
    + `ConstBodyCreationSettings.getMassPropertiesOverride()`
    + `ConstCharacterVirtual.getActiveContacts()`
    + `ConstContact.getCharacterB()`
    + `Skeleton.getJoint()`
    + `Skeleton.getJoints()`
    + `SkeletonRef.getJoint()`
    + `SkeletonRef.getJoints()`
    + `SoftBodyCreationSettings.getSettings()`
    + `SoftBodyMotionProperties.getFace()`
    + `SoftBodyMotionProperties.getFaces()`
    + `SoftBodyMotionProperties.getSettings()`
  + Generalized 2 methods:
    + `SoftBodyCreationSettings.setCollisionGroup()`
    + `BodyCreationSettings.setCollisionGroup()`

+ Bugfixes:
  + unimplemented `CharacterVirtual.getTransformedShape()`
  + 2 logic errors in `CustomCharacterContactListener`
  + assertion failure in `JoltPhysicsObject` while creating a `SoftBodyVertex`

+ Added 2 interfaces:
  + `ConstCollisionGroup`
  + `ConstGroupFilter`

+ Added many public methods to the libraries.

## Version 0.9.8 released on 30 March 2025

+ API changes:
  + Removed the `containsBody()` method from the `PhysicsSystem` class.
  + Deleted the public "user data" accessors from the `Shape` class.
  + Redeclared the `ConvexHullBuilder` constructor.
  + Changed `VehicleConstraint` to manage the step listener
    like a contained object.
  + Added chaining to 41 public methods.
  + Changed the return types of the `getHits()` methods in the
   `AllHitCollideShapeCollector` and `AllHitRayCastBodyCollector` classes.
  + Corrected the return type of `SoftBodyCreationSettings.getSettings()`.

+ Bugfixes:
  + `Shape` throws an `UnsatisfiedLinkError`
  + `getHit()` doesn't return a new object
  + silently starting extra cleaner threads
  + logic error in MeshShapeSettings.cpp
  + logic errors in `countDebugTriangles()` and `copyDebugTriangles()`
  + bugfix: unimplemented `putEdgeIndices()` method

+ Added classes:
  + `AllHitCastRayCollector`
  + `AllHitCastShapeCollector`
  + `AllHitCollidePointCollector`
  + `AllHitCollideShapeBodyCollector`
  + `AllHitTransformedShapeCollector`
  + `AnyHitCastRayCollector`
  + `AnyHitCastShapeCollector`
  + `AnyHitCollideShapeCollector`
  + `CharacterRefC`
  + `CharacterVirtualRefC`
  + `ClosestHitCollideShapeCollector`
  + `CsrFace`
  + `Float2`
  + `GetTrianglesContext`
  + `PhysicsMaterialRefC`
  + `ScaleHelpers`
  + `ShapeSettingsRefC`
  + `SupportingFace`
  + `TransformedShape`
  + `TransformedShapeCollector`
  + `VertexArray`

+ Added interfaces:
  + `ConstFace`
  + `ConstMotionProperties`
  + `ConstSoftBodyMotionProperties`
  + `ConstSoftBodyVertex`

+ Implemented revision counting for collision shapes.
+ Added many public constructors and methods to the libraries.
+ Defined another desktop platform:  Linux_LoongArch64
+ Updated the Jolt source code and assets to 0373ec0 (=v5.3.0).
+ Updated the jSnapLoader library to v1.1.1-stable .
+ Updated the OSHI library to v6.8.0 .

## Version 0.9.7 released on 6 March 2025

+ API changes:
  + Renamed the `RVec3.addLocal()` method to `addInPlace()`.
  + Added a return value to the `Jolt.newFactory()` method.

+ Bugfixes:
  + Debug builds suppress diagnostic output
  + `product()` methods always return an identity matrix

+ Added 2 desktop platforms:  "Linux64_fma" and "Windows64_avx2".
+ Added the `ConstShapeSettings` interface.
+ Added many public constructors and methods to the libraries.

## Version 0.9.6 released on 20 February 2025

+ API changes:
  + Renamed `CharacterVsCharacterCollisionSimple.getCharactersAsArray()`.
  + Delete 5 trig functions from `Std` in favor of their `Jolt` replacements.

+ Bugfixes:
  + `ClassCastException` in "BoatTest.java" with flavor=Dp
  + native assertion failures at DMat44.h:115
  + out-of-range error in `CharacterVsCharacterCollisionSimple`

+ Switched to LLVM when compiling (but not cross-compiling) on Linux.
+ Added V-HACD v4.1.0 source code to the project.

+ Added classes, enums, and interfaces to the libraries:
  + `CharacterId`
  + `ConstSoftBodyContactSettings`
  + `ConvexHull`
  + `CustomSoftBodyContactListener`
  + `Decomposer`
  + `FillMode`
  + `InvBind`
  + `Parameters`
  + `ProgressListener`
  + `Skinned`
  + `SkinWeight`
  + `SoftBodyContactListener`
  + `SoftBodyContactSettings`
  + `SoftBodyManifold`
  + `SoftBodyMotionProperties`
  + `SoftBodyShape`
  + `SoftBodyValidateResult`
  + `SoftBodyVertex`

+ Added many public methods to the libraries.
+ Updated the Jolt source code and assets to c1bdc5a (=sg250217).

## Version 0.9.5 released on 20 January 2025

+ Bugfix:  heap corruption in `ConvexHullShapeSettings.createSettings()`
+ Bugfix:  `UnsatisfiedLinkError` in `VehicleConstraintSettings` on Windows

+ Added support for 4 Android platforms.
+ Added classes and interfaces to the libraries:
  + `RandomNumberEngine`
  + `SkeletonMapper`
  + `SkeletonMapperRef`
  + `VehicleAntiRollBar`
  + `VehicleCollisonTesterCastSphere`
  + `VehicleCollisonTesterCastSphereRef`
  + `VehicleEngine`
  + `VehicleTransmission`
+ Added many public methods to the libraries.

## Version 0.9.4 released on 6 January 2025

+ API changes:
 + Renamed 25 public static methods in the `Op` class.
 + Split off the `Std` class from the `Jolt` class.
 + Split off the "com.stephengold.joltjni.std" package.
 + Renamed the `UniformRealDistribution` class.
 + Renamed the `Vec3.add()` method.
 + Deleted 3 classes from the libraries:
   + `TrackedVehicleControllerRef`
   + `VehicleControllerRef`
   + `WheeledVehicleControllerRef`
 + Renamed the `Ragdoll.getBodyIDs()` method.
 + Moved the `cDefaultConvexRadius` constant to the `Jolt` class.
 + Altered the value returned by the `AaBox.biggest()` method.
 + Altered the semantics of the `BodyIdVector.get()` method.
 + Altered the signature of the `BodyIdArray.set()` method.
 + Altered the signature of the `SkeletonPose.setSkeleton()` method.
 + Added an argument to the `Part.getToParent()` method.
 + Altered the return type of the `BodyIdArray.get()` method.
 + Altered the default values returned by the `getMaxHeightValue()` and
   `getMinHeightValue()` methods in the `HeightfiedShapeSettings` class.
 + Deleted a redundant `addShape()` method from
   the `CompoundShapeSettings` class.
 + Redesigned the `CharacterVsCharacterCollisionSimple` class.
 + De-publicized the `Wheel.newWheel()` method.

+ Bug fixes:
 + crash due to use-after-free when a `PhysicsSystem` gets cleaned
   before a character or `Ragdoll`
 + premature cleaning of various physics objects
 + crash due to uninitialized data in `ConvexHullBuilder.initialize()`
 + assertion error while instantiating a `PhysicsScene`
 + lossy casts in 4 `PlaneShape` getters
 + `SkeletonPose.getJointMatrices()` returns an invalid pointer
 + methods that should return `null` but are unabled to:
   + `RagdollSettings.createRagdoll()`
   + `RagdollSettingsRef.createRagdoll()`
   + `Contact.getCharacterB()`
 + memory leaks in `ObjectStreamIn`

+ Added classes and enums to the libraries:
  + `AddConvexRadiusSupport`
  + `AdditionalConstraint`
  + `ChbEdge`
  + `ChbFace`
  + `ConvexHullBuilder`
  + `EConstraintOverride`
  + `EResult`
  + `EStreamType`
  + `ESupportMode`
  + `HeightFieldShapeConstants`
  + `Joint`
  + `Mat44Array`
  + `ObjectStreamOut`
  + `PhysicsMaterialSimple`
  + `PhysicsSceneResult`
  + `RagdollResult`
  + `ShapeList`
  + `Sphere`
  + `Stats`
  + `StreamInWrapper`
  + `StringStream`
  + `Support`
  + `SupportBuffer`

+ Added many public constants and public methods to the libraries.
+ Added chaining capability to 7 methods.
+ Updated the Jolt source code and assets to ba8beb8 (=sg250106).

## Version 0.9.3 released on 13 November 2024

+ API changes:
  + Redesigned the `BroadPhase` class.
  + Changed the semantics of `BroadPhaseCastResult.getBodyId()` and
    `ConstBodyCreationSettings.getMassPropertiesOverride()`.
  + Replaced the `va()` method in the `ConstJoltPhysicsObject` interface
    with non-final `targetVa()` .
  + Deleted the `getUserData()` and `setUserData()` methods from
    the `Constraint` class.
  + Finalized the `GroupFilterRef` and `WheelSettingsTvRef` classes.

+ Bug fixes:
  + dynamic linkage failures and unimplemented methods
  + `Vec3.add()` always returns `(0,0,0)`
  + many premature garbage-collection bugs
  + some ref targets instantiated as owners
  + native assert while creating an empty `ConvexHullShapeSettings`
  + crash when a collision group has a `null` filter
  + assertion failure while instantiating `MotorcycleControllerSettings`
  + assertion failures in the `JoltPhysicsObject` constructor
    and `setVirtualAddress()`
  + index out of range in `ConstraintVsCOMChangeTest.Initialize()`
  + `Constraint.newConstraint()` returns the wrong subclass
  + unable to cast `VehicleController`
  + `ConstraintSettings.getControllerType()` can return wrong values
  + `IllegalStateException` in `MotorcycleTest`

+ Added many public methods to the library.
+ Added chaining capability to many methods.
+ Implemented Perlin noise.
+ Added the `ConstTwoBodyConstraint` interface to the library.

+ Added classes to the library:
  + `AllHitCollideShapeCollector`
  + `BodyIdArray`
  + `ClosestPoint`
  + `CollisionDispatch`
  + `PathConstraintPath`
  + `PathConstraintPathRef`
  + `PathConstraintPathHermite`
  + `SubShapeIdCreator`
  + `TwoBodyConstraintRef`
  + `TwoBodyConstraintSettingsRef`
  + `VehicleConstraintRef`

+ Split the "testjoltjni.app.samples" package into many packages.
+ Updated the Jolt source code and assets to 2d7176a (=sg241107).

## Version 0.9.1 released on 30 October 2024

+ Finalized the `ObjectStreamIn` class.
+ Bugfix:  various methods lack a native implementation
+ Bugfix:  some native objects could be freed more than once
+ Bugfix:  some `NonCopyable` native objects are never freed
+ Added the `TempAllocatorImplWithMallocFeedback` class (issue #3)
+ Added many public methods to the library.
+ Further reorganization of the "glue" source files.

## Version 0.9.0 released on 17 October 2024

+ Bugfix:  `Body.setCollisionGroup()` lacks a native implementation
+ Bugfix:  wrong argument type in implementation of `RMat44.setElement()`
+ Bugfix:  2 missing `TRACE_NEW()` macros
+ Renamed the `CollisionGroup.setSubGroupID()` method for style conformance.
+ Removed the `PhysicsSettings.getSystem()` method

+ Added classes to the library:
  + `ClosestHitCastRayCollector`
  + `ClosestHitCastShapeCollector`
  + `Edge`
  + `Face`
  + `IgnoreMultipleBodiesFilter`
  + `MotorcycleController`
  + `MotorcycleControllerSettings`
  + `Mutex`
  + `PathConstraint`
  + `PathConstraintSettings`
  + `PulleyConstraint`
  + `PulleyConstraintSettings`
  + `RackAndPinionConstraint`
  + `RackAndPinionConstraintSettings`
  + `SoftBodyCreationSettings`
  + `SoftBodySharedSettings`
  + `SoftBodySharedSettingsRef`
  + `SwingTwistConstraint`
  + `SwingTwistConstraintSettings`
  + `TrackedVehicleController`
  + `TrackedVehicleControllerRef`
  + `TrackedVehicleControllerSettings`
  + `WheelSettingsTv`
  + `WheelSettingsTvRef`
  + `WheelTv`
  + `Vec4`
  + `VehicleCollisionTesterCastCylinder`
  + `VehicleCollisionTesterCastCylinderRef`
  + `VehicleDifferentialSettings`
  + `VehicleEngineSettings`
  + `VehicleTrackSettings`
  + `VehicleTransmissionSettings`
  + `Vertex`
  + `VertexAttributes`
  + `Volume`

+ Added 3 enums to the library:
  + `EBendType`
  + `ELraType`
  + `ETransmissionMode`

+ Added 4 interfaces to the library:
  + `ConstVertexAttributes`
  + `ConstSoftBodySharedSettings`
  + `ConstSoftBodyCreationSettings`
  + `TriFunction`
  + `Vec4Arg`

+ Added many public methods to the library.

## Version 0.8.0 released on 6 October 2024

+ Moved all methods equivalent to overloaded operators to a new package.
+ Renamed `DrawSettings` to distinguish it from `SkeletonPose::DrawSettings`.
+ Bugfix: `CharacterVirtual.toRef()` returns the wrong kind of reference
+ Bugfix: `StateRecorder` read methods lack the old values

+ Added classes to the library:
  + `AllHitRayCastBodyCollector`
  + `BodyManager`
  + `BodyVector`
  + `BroadPhase`
  + `BroadPhaseBruteForce`
  + `BroadPhaseQuadTree`
  + `CharacterContactListener`
  + `CharacterContactSettings`
  + `CharacterVsCharacterCollision`
  + `CharacterVsCharacterCollisionSimple`
  + `CollisionGroup`
  + `Color`
  + `CustomCharacterContactListener`
  + `CustomPhysicsStepListener`
  + `DefaultBroadPhaseLayerFilter`
  + `DefaultObjectLayerFilter`
  + `DefaultRandomEngine`
  + `EmptyShape`
  + `EmptyShapeSettings`
  + `ExtendedUpdateSettings`
  + `GroupFilter`
  + `GroupFilterTable`
  + `GroupFilterTableRef`
  + `PhysicsMaterialList`
  + `PhysicsStepListener`
  + `PhysicsStepListenerContext`
  + `SkeletonPoseDrawSettings`
  + `StreamIn`
  + `SubShape`
  + `Triangle`
  + `UniformIntDistribution`
  + `VehicleCollisionTester`
  + `VehicleCollisionTesterRay`
  + `VehicleCollisionTesterRayRef`
  + `VehicleConstraint`
  + `VehicleConstraintSettings`
  + `VehicleController`
  + `VehicleControllerSettings`
  + `VehicleControllerSettingsRef`
  + `Wheel`
  + `WheeledVehicleController`
  + `WheeledVehicleControllerRef`
  + `WheeledVehicleControllerSettings`
  + `WheelSettings`
  + `WheelSettingsWv`
  + `WheelSettingsWvRef`
  + `WheelWv`

+ Added 3 enums to the library:
  + `ECastShadow`
  + `ECullMode`
  + `EDrawMode`
+ Added many public methods to the library.
+ Updated the Jolt source code and assets to fed2b6c (=sg240929).

## Version 0.7.0 released on 12 September 2024

+ Moved the `RefTarget` interface to a new package.
+ Package-protected many methods and no-arg constructors.
+ Bugfix:  `_DEBUG` is #defined in Release builds.
+ Bugfix:  initial user data of a shape isn't always zero.

+ Added classes to the library:
  + `Array`
  + `BodyFilter`
  + `BodyLockInterfaceNoLock`
  + `BodyLockRead`
  + `BodyLockWrite`
  + `BroadPhaseCastResult`
  + `BroadPhaseLayerFilter`
  + `BroadPhaseQuery`
  + `CastRayCollector`
  + `CastShapeCollector`
  + `CollidePointCollector`
  + `CollidePointResult`
  + `CollideSettingsBase`
  + `CollideShapeBodyCollector`
  + `CollideShapeCollector`
  + `CollideShapeSettings`
  + `CustomCastShapeCollector`
  + `CustomCollidePointCollector`
  + `CustomCollideShapeBodyCollector`
  + `CustomCollideShapeCollector`
  + `CustomRayCastBodyCollector`
  + `CustomRayCastCollector`
  + `DebugRenderer`
  + `DebugRendererRecorder`
  + `DrawSettings`
  + `EStateRecorderState`
  + `JointState`
  + `Mt19937`
  + `NarrowPhaseQuery`
  + `NarrowPhaseStat`
  + `ObjectLayerFilter`
  + `ObjectStreamIn`
  + `OffsetCenterOfMassShapeSettings`
  + `OffsetCenterOfMassShape`
  + `Part`
  + `PhysicsScene`
  + `PhysicsSceneRef`
  + `Ragdoll`
  + `RagdollRef`
  + `RagdollSettings`
  + `RagdollSettingsRef`
  + `RayCast`
  + `RayCastBodyCollector`
  + `RayCastResult`
  + `RayCastSettings`
  + `Ref`
  + `RRayCast`
  + `RShapeCast`
  + `ShapeCastResult`
  + `ShapeCastSettings`
  + `ShapeFilter`
  + `Skeleton`
  + `SkeletonAnimation`
  + `SkeletonAnimationRef`
  + `SkeletonPose
  + `SkeletonRef`
  + `SpecifiedBroadPhaseLayerFilter`
  + `SpecifiedObjectLayerFilter`
  + `StreamOut`
  + `StreamOutWrapper`
  + `StateRecorder`
  + `StateRecorderFilter`
  + `StateRecorderImpl`
  + `TaperedCapsuleShape`
  + `TaperedCapsuleShapeSettings`
  + `TaperedCylinderShape`
  + `TaperedCylinderShapeSettings`
  + `UniformRealDistribution`

+ Added 2 enums to the library:
  + `EActiveEdgeMode`
  + `ECollectFacesMode`

+ Added many public methods to the library.
+ Added package-level Javadoc.
+ Merged `Ref<>` implementations into corresponding `RefTarget` source files.
+ Updated Jolt source code and assets to 5da6ac8 (=sg240907).

## Version 0.6.0 released on 28 August 2024

+ Renamed the `RefShape` class to `ShapeRef`.
+ Bugfix:  JVM crashes when `OnBodyDeactivated()` invoked by a native thread.
+ Bugfix:  work around `JobSystemSingleThreaded` deadlocks on Windows.

+ Added classes to the library:
  + `BodyIdVector`
  + `Character`
  + `CharacterBase`
  + `CharacterBaseSettings`
  + `CharacterRef`
  + `CharacterSettings`
  + `CharacterSettingsRef`
  + `CharacterVirtual`
  + `CharacterVirtualRef`
  + `CharacterVirtualSettings`
  + `CharacterVirtualSettingsRef`
  + `ConeConstraint`
  + `ConeConstraintSettings`
  + `CollideShapeResult`
  + `Constraint`
  + `Constraints`
  + `ConstraintRef`
  + `ConstraintSettings`
  + `ConstraintSettingsRef`
  + `Contact`
  + `ContactList`
  + `ContactManifold`
  + `ContactSettings`
  + `DistanceConstraint`
  + `DistanceConstraintSettings`
  + `FixedConstraint`
  + `FixedConstraintSettings`
  + `GearConstraint`
  + `GearConstraintSettings`
  + `HingeConstraint`
  + `HingeConstraintSettings`
  + `MotorSettings`
  + `PhysicsMaterial`
  + `PhysicsMaterialRef`
  + `Plane`
  + `PlaneShape`
  + `PlaneShapeSettings`
  + `PointConstraint`
  + `PointConstraintSettings`
  + `RMat44`
  + `SixDofConstraint`
  + `SixDofConstraintSettings`
  + `SliderConstraint`
  + `SliderConstraintSettings`
  + `SpringSettings`
  + `SubShapeId`
  + `SubShapeIdPair`
  + `TwoBodyConstraint`
  + `TwoBodyConstraintSettings`

+ Added enums to the library:
  + `EAxis`
  + `EBackFaceMode`
  + `EConstraintSubType`
  + `EConstraintSpace`
  + `EConstraintType`
  + `EGroundState`
  + `EMotorState`
  + `ESpringMode`
  + `ESwingType`
  + `ValidateResult`

+ Added interfaces to the library:
  + `ConstBody`
  + `ConstCharacter`
  + `ConstCharacterBase`
  + `ConstCharacterBaseSettings`
  + `ConstCharacterSettings`
  + `ConstCharacterVirtual`
  + `ConstCharacterVirtualSettings`
  + `ConstConstraint`
  + `ConstConstraintSettings`
  + `ConstContact`
  + `ConstPhysicsMaterial`
  + `ConstPlane`
  + `ConstRMat44`

+ Added many public methods to the library.
+ Updated Jolt source code to 8feb90c (=sg240827).
+ Updated jSnapLoader to v1.0.0-stable .
+ Reorganized the "glue" source files into multiple directories.

## Version 0.5.0 released on 1 August 2024

+ Split off the Jolt Physics enums into a "joltjni.enumerate" package.
+ Use GCC v9 when compiling for the Linux_ARM32hf platform.
+ Added the `RefShape` class to the library.
+ Added a no-argument constructor for `MutableCompoundShape`.
+ Added 2 public methods to the library:
  + `CompoundShape.getNumSubShapes()`
  + `Shape.toRef()`

## Version 0.4.1 released on 30 July 2024

+ Split off the read-only interfaces into a "joltjni.readonly" package.
+ Added support for 2 Linux-on-ARM platforms.
+ Began using jSnapLoader to select native libraries for testing.
+ Purged JMonkeyEngine code from the project and simplified the license.

## Version 0.3.2 released on 24 July 2024

+ Added many methods.
+ Added the `cDefaultConvexRadius` constant.
+ Added classes to the library:
  + `BodyLockInterface`
  + `BodyLockInterfaceLocking`
  + `CompoundShape`
  + `CompoundShapeSettings`
  + `MutableCompoundShape`
  + `MutableCompoundShapeSettings`
  + `RotatedTranslatedShape`
  + `RotatedTranslatedShapeSettings`
  + `SharedMutex`
  + `SharedMutexBase`
  + `StaticCompoundShape`
  + `StaticCompoundShapeSettings`
  + `TriangleShape`
  + `TriangleShapeSettings`

## Version 0.3.1 released on 20 July 2024

+ Bugfix:  memory leak in `MassProperties`
+ Added many methods.
+ Added classes and interfaces to the library:
  + `BroadPhaseLayerInterface`
  + `ConstBodyCreationSettings`
  + `ConstBroadPhaseLayerInterface`
  + `ConstMassProperties`
  + `ConstObjectLayerPairFilter`
  + `ConstObjectVsBroadPhaseLayerFilter`
  + `EAllowedDofs`
  + `EOverrideMassProperties`
  + `Mat44`
  + `Mat44Arg`
  + `ObjectLayerPairFilter`
  + `ObjectVsBroadPhaseLayerFilter`
  + `UVec4`
  + `UVec4Arg`

## Version 0.3.0 released on 16 July 2024

+ Added a `java.lang.ref.Cleaner` to automatically free native
  objects (as an alternative to explicitly closing each physics object).
+ Deleted the `JoltPhysicsObject.unassignNativeObject()` method.
+ Deleted the `ShapeSettings.createShape()` method.
+ Added many methods.
+ Added classes and interfaces to the library:
  + `CapsuleShapeSettings`
  + `ConstAaBox`
  + `ConstBodyId`
  + `ConstJoltPhysicsObject`
  + `ConstShape`
  + `CylinderShapeSettings`
  + `RefTarget`
  + `ScaledShapeSettings`
  + `ShapeRefC`
  + `ShapeResult`
  + `ShapeSettingsRef`

## Version 0.2.0 released on 9 July 2024

For development only. Not for production use.

+ Added many classes and methods.
+ Made the automated testing more systematic.
+ Worked around deadlocks in 2 destructors when running on Windows.
+ Solved a `SIGTRAP` in ConvexHullShape.cpp .
+ Shortened the names of 30 glue files.
+ Re-organized the test sourcecode into 3 new packages.
+ Modified `Shape.newShape()` to accept a zero argument.
+ Reduced the recommended number of threads when there are >9 CPUs.
+ Corrected the return type of `ConvexHullShapeSettings.createShape()` .

## Version 0.1.10 released on 3 July 2024

Initial baseline pre-release, for development only. Not for production use.
