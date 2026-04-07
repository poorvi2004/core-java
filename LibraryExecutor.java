class LibraryExecutor{
 public static void main(String[] a){
  Library ref =new Library();
  boolean added;
  added = ref.addBook("Java");
  System.out.println(added);
  added = ref.addBook("Python");
  System.out.println(added);
  added = ref.addBook("C++");
  System.out.println(added);
  added = ref.addBook("DSA");
  System.out.println(added);
  added = ref.addBook("OS");
  System.out.println(added);
  added = ref.addBook("DBMS");
  System.out.println(added);
  added = ref.addBook("CN");
  System.out.println(added);
  added = ref.addBook("AI");
  System.out.println(added);
  added = ref.addBook("ML");
  System.out.println(added);
  added = ref.addBook("Cloud");
  System.out.println(added);
  added = ref.addBook("Spring");
  System.out.println(added);
  added = ref.addBook("Hibernate");
  System.out.println(added);
  added = ref.addBook("React");
  System.out.println(added);
  ref.getBook();
  boolean updated = ref.updateBook("Java", "CoreJava Book");
  System.out.println(updated + " Is Updated");
  ref.getBook();
  System.out.println(ref.deleteBook("DSA"));
  System.out.println(ref.deleteBook("InvalidBook"));
  ref.getBook();
 }
}