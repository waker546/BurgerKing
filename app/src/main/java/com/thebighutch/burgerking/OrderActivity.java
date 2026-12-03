package com.thebighutch.burgerking;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class OrderActivity extends AppCompatActivity {
    ArrayList<Integer> ordered=new ArrayList<Integer>();
    MenuItem food1,food2,food3,food4,food5,food6;
    ArrayList<Integer> quantities=new ArrayList<Integer>();
    TextView count1,count2,count3,count4,count5,count6;
    ArrayList<MenuItem> order=new ArrayList<MenuItem>();
    TextView price1, price2, price3, price4, price5, price6;
    ArrayList<TextView> counts=new ArrayList<TextView>();

    ArrayList<TextView> prices=new ArrayList<TextView>();
    ImageView pic1, pic2,pic3,pic4,pic5,pic6;
    ArrayList<ImageView> pics=new ArrayList<ImageView>();
    double subtotal;
    TextView sum;
    EditText type;
    Button apply, place;
    boolean code1Used=false;
    boolean code2Used=false;
    TextView phone;
    int amtZ;
    int amtB;
    TextView zCount,zCost,bCount,bCost;
    double tax;
    double total;
    TextView taxView,totalView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_order);
        ordered=getIntent().getIntegerArrayListExtra("ORDERED");
        amtZ=getIntent().getIntExtra("ZSAUCE",0);
        amtB=getIntent().getIntExtra("BSAUCE",0);
        food1=new MenuItem(9.99,getDrawable(R.drawable.two_cburger),"Two Cheeseburger Meal");
        food2=new MenuItem(11.49,getDrawable(R.drawable.whopper),"Whopper Meal");
        food3=new MenuItem(13.79,getDrawable(R.drawable.bacon_king),"Bacon King Meal");
        food4=new MenuItem(10.79,getDrawable(R.drawable.c_sandwich),"Original Chicken Sandwich Meal");
        food5=new MenuItem(10.79,getDrawable(R.drawable.big_fish), "Big Fish Meal");
        food6=new MenuItem(3.99,getDrawable(R.drawable.c_fries),"Chicken Fries");
        count1=(TextView) findViewById(R.id.count1);
        count2=(TextView) findViewById(R.id.count2);
        count3=(TextView) findViewById(R.id.count3);
        count4=(TextView) findViewById(R.id.count4);
        count5=(TextView) findViewById(R.id.count5);
        count6=(TextView) findViewById(R.id.count6);
        price1=(TextView) findViewById(R.id.cost1);
        price2=(TextView) findViewById(R.id.cost2);
        price3=(TextView) findViewById(R.id.cost3);
        price4=(TextView) findViewById(R.id.cost4);
        price5=(TextView) findViewById(R.id.cost5);
        price6=(TextView) findViewById(R.id.cost6);
        pic1=(ImageView) findViewById(R.id.foodPic1);
        pic2=(ImageView) findViewById(R.id.foodPic2);
        pic3=(ImageView) findViewById(R.id.foodPic3);
        pic4=(ImageView) findViewById(R.id.foodPic4);
        pic5=(ImageView) findViewById(R.id.foodPic5);
        pic6=(ImageView) findViewById(R.id.foodPic6);
        sum=(TextView) findViewById(R.id.subtotal);
        type=(EditText) findViewById(R.id.promoEntry);
        apply=(Button) findViewById(R.id.applyCode);
        phone=findViewById(R.id.callB);
        zCount=findViewById(R.id.countZ);
        bCount=findViewById(R.id.countB);
        zCost=findViewById(R.id.costZ);
        bCost=findViewById(R.id.costB);
        taxView=findViewById(R.id.tax);
        totalView=findViewById(R.id.total);
        place=findViewById(R.id.place);
        pics.add(pic1);
        pics.add(pic2);
        pics.add(pic3);
        pics.add(pic4);
        pics.add(pic5);
        pics.add(pic6);
        prices.add(price1);
        prices.add(price2);
        prices.add(price3);
        prices.add(price4);
        prices.add(price5);
        prices.add(price6);
        counts.add(count1);
        counts.add(count2);
        counts.add(count3);
        counts.add(count4);
        counts.add(count5);
        counts.add(count6);
        phone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent call= new Intent(Intent.ACTION_DIAL);
                call.setData(Uri.fromParts("tel", "6674061235",null));
                if(call.resolveActivity(getPackageManager())!=null){
                    startActivity(call);
                }
            }
        });

        for(Integer n:ordered){
            if(n==1){
                if(!order.contains(food1)){
                    order.add(food1);
                    quantities.add(1);
                }else{
                    quantities.set(order.indexOf(food1),quantities.get(order.indexOf(food1))+1);
                }
            }else if(n==2){
                if(!order.contains(food2)){
                    order.add(food2);
                    quantities.add(1);
                }else{
                    quantities.set(order.indexOf(food2),quantities.get(order.indexOf(food2))+1);
                }
            }else if(n==3){
                if(!order.contains(food3)){
                    order.add(food3);
                    quantities.add(1);
                }else{
                    quantities.set(order.indexOf(food3),quantities.get(order.indexOf(food3))+1);
                }
            }else if(n==4){
                if(!order.contains(food4)){
                    order.add(food4);
                    quantities.add(1);
                }else{
                    quantities.set(order.indexOf(food4),quantities.get(order.indexOf(food4))+1);
                }
            }else if(n==5){
                if(!order.contains(food5)){
                    order.add(food5);
                    quantities.add(1);
                }else{
                    quantities.set(order.indexOf(food5),quantities.get(order.indexOf(food5))+1);
                }
            }else{
                if(!order.contains(food6)){
                    order.add(food6);
                    quantities.add(1);
                }else{
                    quantities.set(order.indexOf(food6),quantities.get(order.indexOf(food6))+1);
                }
            }
        }
        if (amtZ>0){
            zCount.setText("Zesty sauce x"+amtZ);
            zCost.setText("$"+Double.toString(amtZ*.25));
        }
        if (amtB>0){
            bCount.setText("BBQ sauce x"+amtB);
            bCost.setText("$"+ amtB * .25);
        }
        for(int i=0;i<order.size();i++){
            pics.get(i).setImageDrawable(order.get(i).getFoodPic());
            counts.get(i).setText("x"+Integer.toString(quantities.get(i)));
            prices.get(i).setText("$"+Double.toString(quantities.get(i)*order.get(i).getPrice()));
            subtotal+=quantities.get(i)*order.get(i).getPrice();
        }
        subtotal+=(amtZ+amtB)*.25;
        tax=((int)((subtotal*.06+.009999)*100))/100.0;
        total=((int)((subtotal+tax)*100))/100.0;
        sum.setText("Subtotal: $"+ ((int) (subtotal * 100)) / 100.0);
        taxView.setText("Tax: $"+ tax);
        totalView.setText("Total: $"+total);
        apply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(type.getText().toString().equals("I<3BK")&&!code1Used){
                    total-=10;
                    totalView.setText("Total: $"+Double.toString(((int)(total*100))/100.0));
                    Toast.makeText(OrderActivity.this,"$10 off",Toast.LENGTH_SHORT).show();
                    code1Used=true;
                }else if(type.getText().toString().equals("WWWWJDTW")&&!code2Used) {
                    total -= 10;
                    totalView.setText("Total: $" + Double.toString(((int) (total * 100)) / 100.0));
                    Toast.makeText(OrderActivity.this,"$10 off",Toast.LENGTH_SHORT).show();
                    code2Used=true;
                }
            }
        });
        place.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent send= new Intent(Intent.ACTION_SENDTO);
                send.setData(Uri.parse("mailto:"));
                send.putExtra(Intent.EXTRA_EMAIL,new String[]{"walkerthutchinson@gmail.com"});
                send.putExtra(Intent.EXTRA_SUBJECT,"Order");
                String email="Order of ";
                for (int i=0;i<order.size();i++){
                    email+=quantities.get(i).toString()+" "+order.get(i).getName()+" ";
                }
                email+="with "+amtZ+" Zesty sauces and "+amtB+" BBQ sauces "+"worth $"+total;
                send.putExtra(Intent.EXTRA_TEXT,email);
                startActivity(Intent.createChooser(send,"pick app"));
            }
        });


    }
}