//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }
    int clientAndroid=1;
    if(clientAndroid==0){
        System.out.println("Install the Android version of the app using the link");
    }else if (clientAndroid==1){
        System.out.println("Install the iOS version of the app using the link");
    }else{
        System.out.println("Download error");
    }


    int clientOS = 1;
    int clientDeviceYear = 2015;

    if (clientOS == 0 && clientDeviceYear < 2015) {
        System.out.println(" Install the lightweight version of the app for iOS using the link");
    }else if (clientOS == 0 && clientDeviceYear >= 2015) {
        System.out.println(" Install the regular version of the app for iOS using the link");
    }else if (clientOS == 1 && clientDeviceYear < 2015) {
        System.out.println("Install the lightweight version of the app for Android using the link");
    }else {
        System.out.println("Install the regular version of the app for Android using the link");
    }


    int year = 2021;

    if (year > 1584 && ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))) {
        System.out.println(year + " The year is a leap year");
    } else if (year > 1584) {
        System.out.println(year + " The year is not a leap year");
    } else {
        System.out.println(" The year is not a leap year 1585");
    }


    int deliveryDistance = 95;
    if (deliveryDistance <= 20) {
        System.out.println( "It will take days:" + 1);
    }else if (deliveryDistance < 20 && deliveryDistance <= 60 ){
        System.out.println("It will take days:" + 2);
    }else if (deliveryDistance > 60 && deliveryDistance <= 100 ){
        System.out.println("It will take days:" + 3);
    }else {
        System.out.println("There is no delivery");
    }


    int monthNumber = 12;
    switch (monthNumber) {
        case 12:
        case 1:
        case 2:
            System.out.println("Winter");
            break;
        case 3:
        case 4:
        case 5:
            System.out.println("Spring");
            break;
        case 6:
        case 7:
        case 8:
            System.out.println("Summer");
            break;
        case 9:
        case 10:
        case 11:
            System.out.println("Autumn");
            break;
        default :
            System.out.println("Error");

    }





}
