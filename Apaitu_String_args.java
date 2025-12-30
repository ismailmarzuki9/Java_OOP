class Apaitu_String_args {
    public static void main (String args[]){

        if (args.length > 0){

            switch(args[0]){
                case "version" :
                    System.out.println("program pertma ku petani kode");
                    break;
                case "help" :
                    System.out.println("|--------------------------|");
                    System.out.println("|----------HelP------------|");
                    System.out.println("|--------------------------|");
                    System.out.println("Petani version \t\t untuk mengecek versi");
                    System.out.println("Petani help \t\t untuk menampilkan bantuan ini");
                    System.out.println("Petani hello \t\t untuk menampilkan pesan hello world");
                    System.out.println("Petani hello [nama] \t untuk menampilkan pesan hello [nama]");
                    break;
                case "hello" :
                    if (args.length > 1){
                        System.out.println("Hello" + args[1]);
                    }else{
                        System.out.println("Hello world");
                    }
                    break;
                default :
                System.out.println("argument tikda sesuai");
            }
        }
    }
}