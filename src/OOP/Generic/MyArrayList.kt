package OOP.Generic

import java.lang.IndexOutOfBoundsException
import java.util.Arrays
import java.util.Arrays.*

class MyArrayList<T>:MyList<T> {
    var array = arrayOfNulls<Any>(10)
    var size = 0
    override fun get(index: Int): T {
//        return array[index].toString()
        if(index in 0 until size) {
            array[index]?.let { return it as T }
        }
        throw IndexOutOfBoundsException()
    }

    override fun add(string: T) {
        if(size >= array.size){
//            val newArray = arrayOfNulls<String>(array.size *2)
//            array.copyInto(newArray)
//            array = newArray
            array = array.copyOf(array.size * 2)
        }
        array[size] = string
        size++
    }

    override fun remove(element: T) {
//        var buf = -1
//        for (i in 0 until size){
//            if(array[i] == element){
//                buf = i
//                continue
//            }
//        }
//        if(buf != -1) {
//            removeAt(buf)
//        }
        for((index, string) in array.withIndex()){
            if(string == element){
                removeAt(index)
                return
            }
        }
    }

    override fun removeAt(index: Int) {
        for (i in index until size - 1) {
            array[i] = array[i + 1]
        }
        // Очищаем последний элемент и уменьшаем размер
        array[size - 1] = null
        size--
    }

    override fun size(): Int {
        return size
    }
}