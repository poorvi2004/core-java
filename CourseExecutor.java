class CourseExecutor{
 public static void main(String[] a){
  Course ref =new Course();
  boolean added;
  added = ref.addTech("Java");
  System.out.println(added);
  added = ref.addTech("Python");
  System.out.println(added);
  added = ref.addTech("C");
  System.out.println(added);
  added = ref.addTech("C++");
  System.out.println(added);
  added = ref.addTech("JS");
  System.out.println(added);
  added = ref.addTech("React");
  System.out.println(added);
  added = ref.addTech("Angular");
  System.out.println(added);
  added = ref.addTech("Spring");
  System.out.println(added);
  added = ref.addTech("Hibernate");
  System.out.println(added);
  added = ref.addTech("SQL");
  System.out.println(added);
  added = ref.addTech("MongoDB");
  System.out.println(added);
  added = ref.addTech("AWS");
  System.out.println(added);
  added = ref.addTech("Azure");
  System.out.println(added);
  added = ref.addTech("Docker");
  System.out.println(added);
  added = ref.addTech("Kubernetes");
  System.out.println(added);
  ref.getTech();
  boolean updated = ref.updateTech("Java", "CoreJava");
  System.out.println(updated + " Is Updated");
  ref.getTech();
  System.out.println(ref.deleteTech("C"));
  System.out.println(ref.deleteTech("InvalidTech"));
  ref.getTech();
 }
}