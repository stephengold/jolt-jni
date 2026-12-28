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

import com.github.stephengold.joltjni.readonly.ConstSubShapeIdPair;

/**
 * Identify a pair of colliding sub-shapes. Immutable except for {@code set()}.
 * (native type: SubShapeIDPair)
 *
 * @author Stephen Gold sgold@sonic.net
 */
final public class SubShapeIdPair
        extends JoltPhysicsObject
        implements ConstSubShapeIdPair {
    // *************************************************************************
    // constructors

    /**
     * Instantiate a default pair.
     */
    public SubShapeIdPair() {
        long pairVa = createDefault();
        setVirtualAddress(pairVa, () -> free(pairVa));
    }

    /**
     * Instantiate a copy of the specified pair.
     *
     * @param original the box to copy (not {@code null}, unaffected)
     */
    public SubShapeIdPair(ConstSubShapeIdPair original) {
        long originalVa = original.targetVa();
        long copyVa = createCopy(originalVa);
        setVirtualAddress(copyVa, () -> free(copyVa));
    }

    /**
     * Instantiate a pair with the specified IDs.
     *
     * @param body1Id the desired ID of the first body
     * @param subShapeId1 the desired ID of the first sub-shape
     * @param body2Id the desired ID of the 2nd body
     * @param subShapeId2 the desired ID of the 2nd sub-shape
     */
    public SubShapeIdPair(
            int body1Id, int subShapeId1, int body2Id, int subShapeId2) {
        long pairVa = create(body1Id, subShapeId1, body2Id, subShapeId2);
        setVirtualAddress(pairVa, () -> free(pairVa));
    }

    /**
     * Instantiate a pair with the specified native object assigned but not
     * owned.
     *
     * @param pairVa the virtual address of the native object to assign (not
     * zero)
     */
    public SubShapeIdPair(long pairVa) {
        setVirtualAddress(pairVa);
    }
    // *************************************************************************
    // public methods

    /**
     * Copy the argument to the current pair.
     *
     * @param source the box to copy (not {@code null}, unaffected)
     */
    public void set(ConstSubShapeIdPair source) {
        long targetVa = va();
        long sourceVa = source.targetVa();
        assign(targetVa, sourceVa);
    }
    // *************************************************************************
    // ConstSubShapeIdPair methods

    /**
     * Return the ID of the first body. The pair is unaffected. (native
     * function: GetBody1ID)
     *
     * @return the {@code BodyID} value
     */
    @Override
    public int getBody1Id() {
        long pairVa = va();
        int result = getBody1Id(pairVa);

        return result;
    }

    /**
     * Return the ID of the 2nd body. The pair is unaffected. (native function:
     * GetBody2ID)
     *
     * @return the {@code BodyID} value
     */
    @Override
    public int getBody2Id() {
        long pairVa = va();
        int result = getBody2Id(pairVa);

        return result;
    }

    /**
     * Return the hashcode for the pair. The pair is unaffected.
     *
     * @return the value
     */
    @Override
    public long getHash() {
        long pairVa = va();
        long result = getHash(pairVa);

        return result;
    }

    /**
     * Return the ID of the first sub-shape. The pair is unaffected. (native
     * function: GetSubShapeID1)
     *
     * @return a {@code SubShapeID} value (typically negative)
     */
    @Override
    public int getSubShapeId1() {
        long pairVa = va();
        int result = getSubShapeId1(pairVa);

        return result;
    }

    /**
     * Return the ID of the 2nd sub-shape. The pair is unaffected. (native
     * function: GetSubShapeID2)
     *
     * @return a {@code SubShapeID} value (typically negative)
     */
    @Override
    public int getSubShapeId2() {
        long pairVa = va();
        int result = getSubShapeId2(pairVa);

        return result;
    }

    /**
     * Test whether the current pair is equivalent to the argument. Both pairs
     * are unaffected. (native operator: binary {@code ==})
     *
     * @param other the pair to compare with (not {@code null}, unaffected)
     * @return {@code true} if equal, {@code false} if unequal
     */
    public boolean isEqual(ConstSubShapeIdPair other) {
        long thisVa = va();
        long otherVa = other.targetVa();
        boolean result = isEqual(thisVa, otherVa);

        return result;
    }
    // *************************************************************************
    // native private methods

    native private static void assign(long targetVa, long sourceVa);

    native private static long create(
            int body1Id, int subShapeId1, int body2Id, int subShapeId2);

    native private static long createCopy(long originalVa);

    native private static long createDefault();

    native private static void free(long pairVa);

    native private static int getBody1Id(long pairVa);

    native private static int getBody2Id(long pairVa);

    native private static long getHash(long pairVa);

    native private static int getSubShapeId1(long pairVa);

    native private static int getSubShapeId2(long pairVa);

    native private static boolean isEqual(long groupVa, long otherVa);
}
