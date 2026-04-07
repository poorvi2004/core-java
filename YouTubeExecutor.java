class YouTubeExecutor{
 public static void main(String[] a){
  YouTube ref =new YouTube();
  boolean added;
  added = ref.addVideo("Video1");
  System.out.println(added);
  added = ref.addVideo("Video2");
  System.out.println(added);
  added = ref.addVideo("Video3");
  System.out.println(added);
  added = ref.addVideo("Video4");
  System.out.println(added);
  added = ref.addVideo("Video5");
  System.out.println(added);
  added = ref.addVideo("Video6");
  System.out.println(added);
  added = ref.addVideo("Video7");
  System.out.println(added);
  added = ref.addVideo("Video8");
  System.out.println(added);
  added = ref.addVideo("Video9");
  System.out.println(added);
  added = ref.addVideo("Video10");
  System.out.println(added);
  added = ref.addVideo("Video11");
  System.out.println(added);
  added = ref.addVideo("Video12");
  System.out.println(added);
  added = ref.addVideo("Video13");
  System.out.println(added);
  added = ref.addVideo("Video14");
  System.out.println(added);
  added = ref.addVideo("Video15");
  System.out.println(added);
  ref.getVideo();
  boolean updated = ref.updateVideo("Video1", "VideoOne");
  System.out.println(updated + " Is Updated");
  ref.getVideo();
  System.out.println(ref.deleteVideo("Video7"));
  System.out.println(ref.deleteVideo("InvalidVideo"));
  ref.getVideo();
 }
}