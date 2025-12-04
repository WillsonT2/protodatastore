package com.example.todolistapp

import androidx.datastore.core.Serializer
import androidx.datastore.core.CorruptionException
import com.google.protobuf.InvalidProtocolBufferException
import java.io.InputStream
import java.io.OutputStream

object TaskSerializer: Serializer<TaskList> {
    override val defaultValue: TaskList = TaskList.getDefaultInstance ()

    override suspend fun readFrom (input: InputStream) : TaskList {
        try {
            return TaskList.parseFrom(input)
        } catch (exception: InvalidProtocolBufferException) {
            throw CorruptionException("Cannot read proto.", exception)
        }
    }
            override suspend fun writeTo (t: TaskList, output: OutputStream) {
                return t.writeTo(output)
            }
}