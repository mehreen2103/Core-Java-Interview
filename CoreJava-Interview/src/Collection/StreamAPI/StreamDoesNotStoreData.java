package Collection.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDoesNotStoreData {
	
	public static void main(String[] args) {

		List<String> names = Arrays.asList("Mehreen", "Noshi");
		Stream<String> stream = names.stream();

		stream.forEach(System.out::println); // pehli baar theek chalega
		stream.forEach(System.out::println); // IllegalStateException — stream already consumed
	}

}
