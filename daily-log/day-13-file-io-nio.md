# Day 13 - Java File I/O and NIO

## What I learned

- `File` is the older `java.io` API, while `Path` models paths and `Files`
  provides filesystem operations in NIO.
- `Files.createDirectories` can create nested directory structures.
  `Files.readString` and `writeString` make small UTF-8 text files simple to
  read and write; `StandardOpenOption.APPEND` adds content instead of
  replacing it.
- `BufferedReader` and `BufferedWriter` support efficient, line-oriented
  character I/O. Byte streams can copy binary data incrementally with a
  reusable buffer.
- `Files.copy`, `move`, `delete` and `deleteIfExists` support common file
  management operations. `Files.list` visits immediate entries, while
  `Files.walk` traverses a directory tree.
- Try-with-resources closes I/O resources automatically. I/O failures should
  be explicitly propagated or handled rather than silently ignored.
- `Serializable` enables Java object serialization, but untrusted serialized
  data must never be deserialized.

## What I implemented

- Added the independent
  `java-foundations/13-file-io-nio/` module with examples for `File`, `Path`,
  `Files`, text and buffered I/O, byte streams, file operations, traversal
  and basic serialization.
- Kept runtime data and compiled classes inside the module's ignored
  `output/` directory, and added Windows CMD compile/run instructions and
  interview revision notes.

## Checks performed

- Pending execution.
