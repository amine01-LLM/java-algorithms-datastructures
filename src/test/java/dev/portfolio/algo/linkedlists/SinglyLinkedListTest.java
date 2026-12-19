package dev.portfolio.algo.linkedlists;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class SinglyLinkedListTest {

    private SinglyLinkedList<Integer> listOf(int... values) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        for (int v : values) {
            list.addLast(v);
        }
        return list;
    }

    @Test
    void newListIsEmpty() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertEquals("[]", list.toString());
    }

    @Test
    void addFirstAndAddLastKeepOrder() {
        SinglyLinkedList<Integer> list = listOf(2, 3);
        list.addFirst(1);
        list.addLast(4);
        assertEquals("[1, 2, 3, 4]", list.toString());
        assertEquals(4, list.size());
    }

    @Test
    void getReturnsElementsAndChecksBounds() {
        SinglyLinkedList<Integer> list = listOf(10, 20, 30);
        assertEquals(10, list.get(0));
        assertEquals(30, list.get(2));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

    @Test
    void removeFirstReturnsValueAndFailsWhenEmpty() {
        SinglyLinkedList<Integer> list = listOf(1, 2);
        assertEquals(1, list.removeFirst());
        assertEquals(2, list.removeFirst());
        assertTrue(list.isEmpty());
        assertThrows(NoSuchElementException.class, list::removeFirst);
    }

    @Test
    void removeByValueHandlesHeadMiddleTailAndMissing() {
        SinglyLinkedList<Integer> list = listOf(1, 2, 3, 4);
        assertTrue(list.remove(1));
        assertTrue(list.remove(3));
        assertTrue(list.remove(4));
        assertFalse(list.remove(99));
        assertEquals("[2]", list.toString());
        list.addLast(5); // tail must still be valid after removing the old tail
        assertEquals("[2, 5]", list.toString());
    }

    @Test
    void containsFindsPresentAndAbsentValues() {
        SinglyLinkedList<Integer> list = listOf(1, 2, 3);
        assertTrue(list.contains(2));
        assertFalse(list.contains(7));
    }

    @Test
    void reverseReversesAndKeepsTailValid() {
        SinglyLinkedList<Integer> list = listOf(1, 2, 3);
        list.reverse();
        assertEquals("[3, 2, 1]", list.toString());
        list.addLast(0);
        assertEquals("[3, 2, 1, 0]", list.toString());

        SinglyLinkedList<Integer> empty = new SinglyLinkedList<>();
        empty.reverse();
        assertTrue(empty.isEmpty());
    }

    @Test
    void iteratorVisitsAllElementsInOrder() {
        int expected = 1;
        for (int value : listOf(1, 2, 3)) {
            assertEquals(expected++, value);
        }
        assertEquals(4, expected);
    }

    @Test
    void rejectsNullValues() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertThrows(NullPointerException.class, () -> list.addFirst(null));
        assertThrows(NullPointerException.class, () -> list.addLast(null));
    }
}
