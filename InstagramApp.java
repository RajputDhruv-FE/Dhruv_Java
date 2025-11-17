class CreateStory{
    public void createStory(String storytxt){
        System.out.println("story created with text:"+storytxt);
    }
}
class PostImage{
        public void uploadImage(String imagetxt){
            System.out.println("image uploaded with text:"+imagetxt);
        }
}
class MakeReel{
    public void createReel(String reelTitle){
            System.out.println("reel created with text:"+reelTitle);
        }
}
class InstaUser{
    public void UserpostImage(String text){
        PostImage p = new PostImage();
        p.uploadImage(text);
    }
    public void UserCreateStory(String text){
        CreateStory sc = new CreateStory();
        sc.createStory(text);
    }
    public void UserCreatereel(String text){
        MakeReel mr = new MakeReel();
        mr.createReel(text);
    }
}

public class InstagramApp{
    public static void main(String[] args) {
        InstaUser u1 = new InstaUser();
        u1.UserCreatereel("user 1 creates the reel");
        u1.UserCreateStory("user 1 creates the story");

        InstaUser u2 = new InstaUser();
        u2.UserpostImage("image posted");
    
        
    }
}