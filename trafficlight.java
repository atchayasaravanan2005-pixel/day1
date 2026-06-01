public class trafficlight {
    public static void main(String[] args){
        String light="Red";
        if(light=="Red"){
            System.out.println("stop");
        }
        else if(light=="yellow"){
            System.out.println("wait");        }
    }     else if(light=="Green"){
            System.out.println("go");
        }
        else{
            System.out.println("invalid light");
        }
    }
}
