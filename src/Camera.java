public class Camera {

    private double y = 0;

    public void update(int height){

        // 👉 ยิ่งสูง กล้องยิ่งเลื่อนขึ้น
        double target = height * 50 - 250;

        if(target < 0){
            target = 0;
        }

        // smooth move ขึ้น
        y += (target - y) * 0.1;
    }

    public int getY(){
        return (int)y;
    }
}