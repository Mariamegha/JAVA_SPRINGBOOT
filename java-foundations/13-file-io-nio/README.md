# Day 13 - Java File I/O and NIO

This independent console module demonstrates file and directory operations
with `java.io` and `java.nio.file`. It uses only the Java standard library and
requires Java 11 or newer (`Files.readString` and `Files.writeString` were
introduced in Java 11).

## Demonstrations

| File | Main ideas |
|---|---|
| `Main.java` | Runs each example, checks results and reports I/O failures |
| `FileBasicsDemo.java` | `File`, nested directories, `mkdirs`, `createNewFile` and file checks |
| `PathFilesDemo.java` | `Path` composition and `Files` directory/file checks |
| `TextReadWriteDemo.java` | UTF-8 text with `Files.writeString`, `APPEND` and `readString` |
| `BufferedIODemo.java` | `BufferedWriter`, `BufferedReader` and append mode |
| `ByteStreamDemo.java` | `InputStream` and `OutputStream` copying with a reusable byte buffer |
| `CopyMoveDeleteDemo.java` | `Files.copy`, `move`, `delete` and `deleteIfExists` |
| `DirectoryTraversalDemo.java` | `Files.list` and recursive `Files.walk`, closed with try-with-resources |
| `SerializationDemo.java` | A small `Serializable` object written and read with object streams |

All demo files are created below this module's `output\data` directory. The
compile output also stays within `output`, and the directory is ignored by Git.
Run the commands from this module's directory:

```cmd
if not exist output\classes mkdir output\classes
javac -d output\classes *.java
java -cp output\classes Main
```

The program creates nested directories and files on each run. Its operations
use fixed paths below `output\data`; the copy/move/delete example only removes
its own files there. Text examples use UTF-8, and streams are closed with
try-with-resources. Methods propagate `IOException` to `Main`, which prints a
failure message and preserves the exception as the cause.

## Serialization warning

Java serialization is included only to illustrate `Serializable`,
`ObjectOutputStream` and `ObjectInputStream`. **Never deserialize untrusted
data.** Deserialization of attacker-controlled object streams can lead to
arbitrary code execution or other security issues. Prefer safer, explicitly
validated data formats for data crossing trust boundaries.

## Interview revision

- `File` is the older `java.io` abstraction; `Path` represents a filesystem
  path, and `Files` provides operations on paths. Prefer `Path` and `Files` for
  new code.
- `Files.createDirectories` creates missing parent directories and is safe if
  the directory already exists. `createDirectory` only creates one directory
  and fails if its parent is missing.
- `Files.readString` and `writeString` are convenient for small text files.
  Supply a charset such as UTF-8; use `APPEND` to append instead of replacing
  existing content.
- Buffered character streams are useful for line-oriented text. For large or
  binary files, process streams incrementally rather than loading all bytes
  into memory.
- A byte-copy loop must write only the number of bytes returned by `read`;
  the buffer's unused trailing bytes are not part of the current chunk.
- `Files.copy` and `Files.move` may take copy options. `Files.delete` fails if
  the path does not exist, while `deleteIfExists` reports whether it removed
  an entry.
- `Files.list` enumerates immediate children; `Files.walk` traverses a tree.
  Both return streams that should be closed, commonly with try-with-resources.
- Try-with-resources closes `AutoCloseable` resources even when an exception
  occurs. Propagate or handle `IOException` explicitly rather than hiding I/O
  failures.
- `Serializable` marks objects eligible for Java object serialization; a
  `serialVersionUID` can identify a class version. It does not make
  deserializing untrusted data safe.

A successful run ends with
`All Day 13 demonstrations and checks completed successfully.`
