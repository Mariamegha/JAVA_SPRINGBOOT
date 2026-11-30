import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 * Discusses type erasure and demonstrates a few visible consequences.
 *
 * Java checks generic types at compile time, then erases type parameters from
 * normal runtime class representations. Bounded parameters become their bound;
 * unbounded parameters become Object. This source cannot display compiler-
 * generated erased bytecode directly. javap -p can inspect compiled class and
 * method signatures, while getGenericInterfaces/getGenericSuperclass etc. show
 * limited generic metadata when it is present.
 */
public class TypeErasureDemo {
    public static class ErasedBox<T> {
        private T value;

        public void set(T value) {
            this.value = value;
        }

        public T get() {
            return value;
        }
    }

    public static boolean demonstrate() {
        List<String> strings = new ArrayList<>();
        strings.add("hello");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(7);

        // Both lists have the runtime class ArrayList, not distinct parameterized classes.
        boolean runtimeListClassesMatch =
                strings.getClass() == numbers.getClass();

        ErasedBox<String> box = new ErasedBox<>();
        box.set("safe");

        // Generic information can survive where the compiler stores it in metadata.
        Type genericSuperclass = ParameterizedChild.class.getGenericSuperclass();
        boolean parameterMetadataVisible =
                genericSuperclass instanceof ParameterizedType;

        // Raw types bypass compile-time type checking and should be avoided.
        @SuppressWarnings({"rawtypes", "unchecked"})
        ErasedBox rawBox = new ErasedBox();
        rawBox.set("raw");
        Object rawValue = rawBox.get();

        // Restrictions:
        // - no primitive type parameters: ErasedBox<int> does not compile
        // - no generic arrays: T[] values = new T[10] does not compile
        // - no new T(): T value = new T() does not compile
        // - static members cannot refer to a class type parameter
        // - overloads that erase to the same signature conflict:
        //   void process(List<String>) and void process(List<Integer>) do not compile

        return runtimeListClassesMatch
                && "safe".equals(box.get())
                && parameterMetadataVisible
                && "raw".equals(rawValue);
    }

    public static class ParameterizedChild extends ErasedBox<String> {
    }
}
