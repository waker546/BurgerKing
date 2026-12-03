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
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<ImageView> foodPics=new ArrayList<ImageView>();
    ImageView pic1,pic2,pic3,pic4,pic5,pic6;
    ArrayList<MenuItem> menu=new ArrayList<MenuItem>();
    MenuItem food1,food2,food3,food4,food5,food6;
    ArrayList<TextView> names=new ArrayList<TextView>();
    TextView name1,name2,name3,name4,name5,name6;
    ArrayList<TextView> costs= new ArrayList<TextView>();
    TextView cost1,cost2,cost3,cost4,cost5,cost6;
    ArrayList<Integer> order=new ArrayList<Integer>();
    Button proceed;
    TextView phone;
    int amtZ=0;
    int amtB=0;







    public void popup(){
        final EditText bbqET = new EditText(MainActivity.this);
        bbqET.setHint("How many?");
        AlertDialog.Builder bbqBuilder = new AlertDialog.Builder(MainActivity.this);
        bbqBuilder.setTitle("How many BBQ?");
        bbqBuilder.setMessage("Pick a number of BBQ sauces for this item or select \"none\".");
        bbqBuilder.setView(bbqET);

        bbqBuilder.setPositiveButton("Add", (dialog, which) -> {
            int addB = Integer.parseInt(bbqET.getText().toString());
            amtB+=addB;

        });

        bbqBuilder.setNegativeButton("None", (dialog, which) -> {
            dialog.cancel();

        });
        final EditText zET = new EditText(MainActivity.this);
        zET.setHint("How many?");
        AlertDialog.Builder zBuilder = new AlertDialog.Builder(MainActivity.this);
        zBuilder.setTitle("How many Zesty sauces?");
        zBuilder.setMessage("Pick a number of Zesty sauces for this item or select \"none\".");
        zBuilder.setView(zET);

        zBuilder.setPositiveButton("Add", (dialog, which) -> {
            int addZ = Integer.parseInt(zET.getText().toString());
            amtZ+=addZ;
            bbqBuilder.create().show();


        });

        zBuilder.setNegativeButton("None", (dialog, which) -> {
            dialog.cancel();
            bbqBuilder.create().show();

        });
        zBuilder.create().show();
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        pic1=(ImageView) findViewById(R.id.foodPic1);
        pic2=(ImageView) findViewById(R.id.foodPic2);
        pic3=(ImageView) findViewById(R.id.foodPic3);
        pic4=(ImageView) findViewById(R.id.foodPic4);
        pic5=(ImageView) findViewById(R.id.foodPic5);
        pic6=(ImageView) findViewById(R.id.foodPic6);
        foodPics.add(pic1);
        foodPics.add(pic2);
        foodPics.add(pic3);
        foodPics.add(pic4);
        foodPics.add(pic5);
        foodPics.add(pic6);
        name1=(TextView) findViewById(R.id.foodItem1);
        name2=(TextView) findViewById(R.id.foodItem2);
        name3=(TextView) findViewById(R.id.foodItem3);
        name4=(TextView) findViewById(R.id.foodItem4);
        name5=(TextView) findViewById(R.id.foodItem5);
        name6=(TextView) findViewById(R.id.foodItem6);
        names.add(name1);
        names.add(name2);
        names.add(name3);
        names.add(name4);
        names.add(name5);
        names.add(name6);
        cost1=(TextView) findViewById(R.id.price1);
        cost2=(TextView) findViewById(R.id.price2);
        cost3=(TextView) findViewById(R.id.price3);
        cost4=(TextView) findViewById(R.id.price4);
        cost5=(TextView) findViewById(R.id.price5);
        cost6=(TextView) findViewById(R.id.price6);
        costs.add(cost1);
        costs.add(cost2);
        costs.add(cost3);
        costs.add(cost4);
        costs.add(cost5);
        costs.add(cost6);
        food1=new MenuItem(9.99,getDrawable(R.drawable.two_cburger),"Two Cheeseburger Meal");
        food2=new MenuItem(11.49,getDrawable(R.drawable.whopper),"Whopper Meal");
        food3=new MenuItem(13.79,getDrawable(R.drawable.bacon_king),"Bacon King Meal");
        food4=new MenuItem(10.79,getDrawable(R.drawable.c_sandwich),"Original Chicken Sandwich Meal");
        food5=new MenuItem(10.79,getDrawable(R.drawable.big_fish), "Big Fish Meal");
        food6=new MenuItem(3.99,getDrawable(R.drawable.c_fries),"Chicken Fries");
        menu.add(food1);
        menu.add(food2);
        menu.add(food3);
        menu.add(food4);
        menu.add(food5);
        menu.add(food6);
        proceed=(Button) findViewById(R.id.next);
        phone=findViewById(R.id.callB);




        phone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent call= new Intent(Intent.ACTION_DIAL);
                call.setData(Uri.parse("tel:6674061235"));
                if(call.resolveActivity(getPackageManager())!=null){
                    startActivity(call);
                    Toast.makeText(MainActivity.this,"2",Toast.LENGTH_SHORT).show();
                }
            }
        });
        for (int i=0; i<menu.size(); i++){
            costs.get(i).setText("$"+Double.toString(menu.get(i).getPrice()));
            foodPics.get(i).setImageDrawable(menu.get(i).getFoodPic());
            names.get(i).setText(menu.get(i).getName());
        }
        pic1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                order.add(1);
                Toast.makeText(MainActivity.this,food1.getName()+" added",Toast.LENGTH_SHORT).show();
                popup();

            }
        });
        pic2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                order.add(2);
                Toast.makeText(MainActivity.this,food2.getName()+" added",Toast.LENGTH_SHORT).show();
                popup();
            }
        });
        pic3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                order.add(3);
                Toast.makeText(MainActivity.this,food3.getName()+" added",Toast.LENGTH_SHORT).show();
                popup();
            }
        });
        pic4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                order.add(4);
                Toast.makeText(MainActivity.this,food4.getName()+" added",Toast.LENGTH_SHORT).show();
                popup();
            }
        });
        pic5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                order.add(5);
                Toast.makeText(MainActivity.this,food5.getName()+" added",Toast.LENGTH_SHORT).show();
                popup();
            }
        });
        pic6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                order.add(6);
                Toast.makeText(MainActivity.this,food6.getName()+" added",Toast.LENGTH_SHORT).show();
                popup();
            }
        });
        proceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent checkout=new Intent(MainActivity.this, OrderActivity.class);
                checkout.putExtra("ORDERED",order);
                checkout.putExtra("ZSAUCE",amtZ);
                checkout.putExtra("BSAUCE",amtB);
                startActivity(checkout);

            }
        });



    }
}