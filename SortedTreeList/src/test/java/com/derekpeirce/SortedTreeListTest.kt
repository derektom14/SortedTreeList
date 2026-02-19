package com.derekpeirce

import assertk.assertThat
import assertk.assertions.containsExactly
import assertk.assertions.isEqualTo
import assertk.assertions.isFalse
import assertk.assertions.isTrue
import org.junit.jupiter.api.Test
import java.util.Comparator
import kotlin.random.Random

class SortedTreeListTest {

    @Test
    fun testSmall() {
        val list = SortedTreeList(Comparator.naturalOrder<Int>())
        list.add(3)
        list.add(7)
        list.add(5)
        assertThat(list).containsExactly(3, 5, 7)
        assertThat(list.indexOf(3)).isEqualTo(0)
        assertThat(list.indexOf(5)).isEqualTo(1)
        assertThat(list.indexOf(7)).isEqualTo(2)
        assertThat(list.indexOf(2)).isEqualTo(-1)
        assertThat(list.indexOf(4)).isEqualTo(-1)
        assertThat(list.indexOf(6)).isEqualTo(-1)
        assertThat(list.indexOf(8)).isEqualTo(-1)

        val iterator = list.listIterator()
        assertThat(iterator.hasNext()).isTrue()
        assertThat(iterator.next()).isEqualTo(3)
        assertThat(iterator.hasNext()).isTrue()
        assertThat(iterator.next()).isEqualTo(5)
        assertThat(iterator.hasNext()).isTrue()
        assertThat(iterator.next()).isEqualTo(7)
        assertThat(iterator.hasNext()).isFalse()

        assertThat(list.toArray()).containsExactly(3, 5, 7)
    }

    @Test
    fun testLarge() {
        val list = SortedTreeList(Comparator.naturalOrder<Int>())
        val refList = (1..1_000).toMutableList()
        val random = Random(12345)
        refList.shuffle(random)
        list.addAll(refList)
        refList.sort()
        assertThat(list).isEqualTo(refList)
    }
}