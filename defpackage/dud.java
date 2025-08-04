package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dud extends chd implements ftc, tm4 {
    public static final ShapeDrawable O0;
    public final SimpleDraweeView J0;
    public final TextView K0;
    public final TextView L0;
    public final View M0;
    public dtc N0;

    static {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        float f = dh4.c().getDisplayMetrics().density * 16.0f;
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = f;
        }
        shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
        O0 = shapeDrawable;
    }

    public dud(Context context) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        int iX = a24.X(14 * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        frameLayout.setPadding(iX2, iX, iX2, iX);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(frameLayout.getContext());
        float f = 40;
        int iX3 = a24.X(dh4.c().getDisplayMetrics().density * f);
        int i = rca.o;
        simpleDraweeView.setId(i);
        simpleDraweeView.setLayoutParams(new FrameLayout.LayoutParams(iX3, iX3, 8388627));
        ((y66) simpleDraweeView.getHierarchy()).h(jlc.h);
        frameLayout.addView(simpleDraweeView);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 16);
        float f2 = 10;
        layoutParams2.leftMargin = me4.c(f2, dh4.c().getDisplayMetrics().density, a24.X(f * dh4.c().getDisplayMetrics().density));
        float f3 = 24;
        layoutParams2.rightMargin = me4.c(f2, dh4.c().getDisplayMetrics().density, a24.X(dh4.c().getDisplayMetrics().density * f3));
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setLayoutParams(layoutParams2);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(linearLayout.getContext());
        int i2 = rca.q;
        textView.setId(i2);
        nte.j.b(textView, yq4.b);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(linearLayout.getContext());
        int i3 = rca.p;
        textView2.setId(i3);
        nte.o.b(textView2, yq4.b);
        linearLayout.addView(textView2);
        Continuation continuation = null;
        urd.B(new fu5(textView, textView2, continuation, 2), linearLayout);
        frameLayout.addView(linearLayout);
        AppCompatImageView appCompatImageView = new AppCompatImageView(frameLayout.getContext(), null);
        int iX4 = a24.X(f3 * dh4.c().getDisplayMetrics().density);
        int i4 = rca.n;
        appCompatImageView.setId(i4);
        appCompatImageView.setLayoutParams(new FrameLayout.LayoutParams(iX4, iX4, 8388629));
        appCompatImageView.setImageResource(qca.a);
        int i5 = 3;
        urd.B(new wua(i5, continuation, 16), appCompatImageView);
        frameLayout.addView(appCompatImageView);
        urd.B(new ql2(i5, continuation, 6), frameLayout);
        super(frameLayout);
        this.J0 = (SimpleDraweeView) frameLayout.findViewById(i);
        this.K0 = (TextView) frameLayout.findViewById(i2);
        this.L0 = (TextView) frameLayout.findViewById(i3);
        this.M0 = frameLayout.findViewById(i4);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        if (pg7Var instanceof btc) {
            this.N0 = (dtc) pg7Var;
            btc btcVar = (btc) pg7Var;
            this.J0.setImageURI(btcVar.b);
            this.K0.setText(btcVar.c);
            this.L0.setText(btcVar.o);
        }
    }

    @Override // defpackage.ftc
    public final void d(u16 u16Var) {
        View view = this.a;
        if (u16Var != null) {
            a24.Z(view, 300L, new p7d(this, 7, u16Var));
        } else {
            view.setOnClickListener(null);
        }
    }
}
