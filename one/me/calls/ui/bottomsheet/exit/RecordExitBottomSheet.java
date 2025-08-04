package one.me.calls.ui.bottomsheet.exit;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a06;
import defpackage.a24;
import defpackage.a5c;
import defpackage.b5c;
import defpackage.bf3;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.fe2;
import defpackage.h5c;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.ik5;
import defpackage.k77;
import defpackage.khb;
import defpackage.l05;
import defpackage.m7c;
import defpackage.n7c;
import defpackage.n7d;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.pda;
import defpackage.pw2;
import defpackage.qda;
import defpackage.s16;
import defpackage.t97;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x54;
import defpackage.y4c;
import defpackage.z4c;
import kotlin.Metadata;
import one.me.calls.ui.bottomsheet.exit.RecordExitBottomSheet;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/calls/ui/bottomsheet/exit/RecordExitBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Ly4c;", "openType", "", "enableRecordInCall", "(Ly4c;Ljava/lang/Boolean;)V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class RecordExitBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] K0;
    public final t97 C0;
    public final t97 D0;
    public final nl0 E0;
    public final nl0 F0;
    public final nl0 G0;
    public final nl0 H0;
    public final nl0 I0;
    public final nl0 J0;

    static {
        khb khbVar = new khb(RecordExitBottomSheet.class, "titleView", "getTitleView()Landroid/widget/TextView;", 0);
        n7c n7cVar = m7c.a;
        K0 = new k77[]{khbVar, wn6.e(n7cVar, RecordExitBottomSheet.class, "subtitleView", "getSubtitleView()Landroid/widget/TextView;", 0), wn6.f(RecordExitBottomSheet.class, "negativeBtn", "getNegativeBtn()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(RecordExitBottomSheet.class, "positiveBtn", "getPositiveBtn()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(RecordExitBottomSheet.class, "recordInfo", "getRecordInfo()Lone/me/sdk/sections/ui/recyclerview/settingsitem/SettingsItemContent;", 0, n7cVar), wn6.f(RecordExitBottomSheet.class, "needRemoveView", "getNeedRemoveView()Lone/me/calls/ui/view/CheckBoxWithPaddingFix;", 0, n7cVar)};
    }

    public RecordExitBottomSheet(Bundle bundle) {
        super(bundle);
        final int i = 0;
        this.C0 = ez3.O(3, new s16(this) { // from class: x4c
            public final /* synthetic */ RecordExitBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                v0a v0aVar = v0a.c;
                qda qdaVar = qda.a;
                RecordExitBottomSheet recordExitBottomSheet = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = RecordExitBottomSheet.K0;
                        return xy6.n(recordExitBottomSheet.getContext());
                    case 1:
                        k77[] k77VarArr2 = RecordExitBottomSheet.K0;
                        TextView textView = new TextView(recordExitBottomSheet.getContext());
                        textView.setId(o1a.g1);
                        nte.c.b(textView, yq4.b);
                        textView.setTextColor(-855638017);
                        textView.setGravity(17);
                        textView.setPadding(0, a24.X(24 * dh4.c().getDisplayMetrics().density), 0, 0);
                        return textView;
                    case 2:
                        k77[] k77VarArr3 = RecordExitBottomSheet.K0;
                        TextView textView2 = new TextView(recordExitBottomSheet.getContext());
                        textView2.setId(o1a.f1);
                        nte.o.b(textView2, yq4.b);
                        textView2.setTextColor(1895825407);
                        textView2.setGravity(17);
                        return textView2;
                    case 3:
                        k77[] k77VarArr4 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton.setId(o1a.b1);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0aVar);
                        oneMeButton.setCustomTheme(qdaVar);
                        return oneMeButton;
                    case 4:
                        k77[] k77VarArr5 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton2 = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton2.setId(o1a.c1);
                        oneMeButton2.setAppearance(s0a.c);
                        oneMeButton2.setSize(v0aVar);
                        oneMeButton2.setCustomTheme(qdaVar);
                        return oneMeButton2;
                    case 5:
                        k77[] k77VarArr6 = RecordExitBottomSheet.K0;
                        n7d n7dVar = new n7d(recordExitBottomSheet.getContext(), null);
                        n7dVar.setDisableStartIconText(true);
                        int i2 = o1a.d1;
                        n7dVar.setId(i2);
                        n7dVar.setItemId(i2);
                        Drawable drawableB = gq3.b(recordExitBottomSheet.getContext(), n1a.g0);
                        if (drawableB != null) {
                            um4.g(drawableB, -48049);
                            um4.i(drawableB, PorterDuff.Mode.SRC_IN);
                        }
                        n7dVar.setStartIcon(drawableB);
                        n7dVar.setType(d7d.b);
                        float[] fArr = new float[8];
                        for (int i3 = 0; i3 < 8; i3++) {
                            fArr[i3] = dh4.c().getDisplayMetrics().density * 16.0f;
                        }
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                        shapeDrawable.getPaint().setColor(qda.c.a.g);
                        n7dVar.setBackground(shapeDrawable);
                        n7dVar.setThemeDepended(j7d.b);
                        return n7dVar;
                    default:
                        k77[] k77VarArr7 = RecordExitBottomSheet.K0;
                        pw2 pw2Var = new pw2(recordExitBottomSheet.getContext(), null);
                        pw2Var.setId(o1a.e1);
                        pw2Var.setText(r1a.m1);
                        nte.i.b(pw2Var, yq4.b);
                        pw2Var.setTextColor(-855638017);
                        t97 t97Var = recordExitBottomSheet.C0;
                        xy6.g((StateListDrawable) t97Var.getValue(), qdaVar);
                        pw2Var.setButtonDrawable((StateListDrawable) t97Var.getValue());
                        pw2Var.setChecked(false);
                        pw2Var.setVisibility(8);
                        pw2Var.setPaddingBetweenCheckbox(a24.X(8 * dh4.c().getDisplayMetrics().density));
                        return pw2Var;
                }
            }
        });
        this.D0 = createViewModelLazy(h5c.class, new wq9(21, new fe2(bundle, 9)));
        final int i2 = 1;
        this.E0 = binding(new s16(this) { // from class: x4c
            public final /* synthetic */ RecordExitBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                v0a v0aVar = v0a.c;
                qda qdaVar = qda.a;
                RecordExitBottomSheet recordExitBottomSheet = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = RecordExitBottomSheet.K0;
                        return xy6.n(recordExitBottomSheet.getContext());
                    case 1:
                        k77[] k77VarArr2 = RecordExitBottomSheet.K0;
                        TextView textView = new TextView(recordExitBottomSheet.getContext());
                        textView.setId(o1a.g1);
                        nte.c.b(textView, yq4.b);
                        textView.setTextColor(-855638017);
                        textView.setGravity(17);
                        textView.setPadding(0, a24.X(24 * dh4.c().getDisplayMetrics().density), 0, 0);
                        return textView;
                    case 2:
                        k77[] k77VarArr3 = RecordExitBottomSheet.K0;
                        TextView textView2 = new TextView(recordExitBottomSheet.getContext());
                        textView2.setId(o1a.f1);
                        nte.o.b(textView2, yq4.b);
                        textView2.setTextColor(1895825407);
                        textView2.setGravity(17);
                        return textView2;
                    case 3:
                        k77[] k77VarArr4 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton.setId(o1a.b1);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0aVar);
                        oneMeButton.setCustomTheme(qdaVar);
                        return oneMeButton;
                    case 4:
                        k77[] k77VarArr5 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton2 = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton2.setId(o1a.c1);
                        oneMeButton2.setAppearance(s0a.c);
                        oneMeButton2.setSize(v0aVar);
                        oneMeButton2.setCustomTheme(qdaVar);
                        return oneMeButton2;
                    case 5:
                        k77[] k77VarArr6 = RecordExitBottomSheet.K0;
                        n7d n7dVar = new n7d(recordExitBottomSheet.getContext(), null);
                        n7dVar.setDisableStartIconText(true);
                        int i22 = o1a.d1;
                        n7dVar.setId(i22);
                        n7dVar.setItemId(i22);
                        Drawable drawableB = gq3.b(recordExitBottomSheet.getContext(), n1a.g0);
                        if (drawableB != null) {
                            um4.g(drawableB, -48049);
                            um4.i(drawableB, PorterDuff.Mode.SRC_IN);
                        }
                        n7dVar.setStartIcon(drawableB);
                        n7dVar.setType(d7d.b);
                        float[] fArr = new float[8];
                        for (int i3 = 0; i3 < 8; i3++) {
                            fArr[i3] = dh4.c().getDisplayMetrics().density * 16.0f;
                        }
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                        shapeDrawable.getPaint().setColor(qda.c.a.g);
                        n7dVar.setBackground(shapeDrawable);
                        n7dVar.setThemeDepended(j7d.b);
                        return n7dVar;
                    default:
                        k77[] k77VarArr7 = RecordExitBottomSheet.K0;
                        pw2 pw2Var = new pw2(recordExitBottomSheet.getContext(), null);
                        pw2Var.setId(o1a.e1);
                        pw2Var.setText(r1a.m1);
                        nte.i.b(pw2Var, yq4.b);
                        pw2Var.setTextColor(-855638017);
                        t97 t97Var = recordExitBottomSheet.C0;
                        xy6.g((StateListDrawable) t97Var.getValue(), qdaVar);
                        pw2Var.setButtonDrawable((StateListDrawable) t97Var.getValue());
                        pw2Var.setChecked(false);
                        pw2Var.setVisibility(8);
                        pw2Var.setPaddingBetweenCheckbox(a24.X(8 * dh4.c().getDisplayMetrics().density));
                        return pw2Var;
                }
            }
        });
        final int i3 = 2;
        this.F0 = binding(new s16(this) { // from class: x4c
            public final /* synthetic */ RecordExitBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                v0a v0aVar = v0a.c;
                qda qdaVar = qda.a;
                RecordExitBottomSheet recordExitBottomSheet = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = RecordExitBottomSheet.K0;
                        return xy6.n(recordExitBottomSheet.getContext());
                    case 1:
                        k77[] k77VarArr2 = RecordExitBottomSheet.K0;
                        TextView textView = new TextView(recordExitBottomSheet.getContext());
                        textView.setId(o1a.g1);
                        nte.c.b(textView, yq4.b);
                        textView.setTextColor(-855638017);
                        textView.setGravity(17);
                        textView.setPadding(0, a24.X(24 * dh4.c().getDisplayMetrics().density), 0, 0);
                        return textView;
                    case 2:
                        k77[] k77VarArr3 = RecordExitBottomSheet.K0;
                        TextView textView2 = new TextView(recordExitBottomSheet.getContext());
                        textView2.setId(o1a.f1);
                        nte.o.b(textView2, yq4.b);
                        textView2.setTextColor(1895825407);
                        textView2.setGravity(17);
                        return textView2;
                    case 3:
                        k77[] k77VarArr4 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton.setId(o1a.b1);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0aVar);
                        oneMeButton.setCustomTheme(qdaVar);
                        return oneMeButton;
                    case 4:
                        k77[] k77VarArr5 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton2 = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton2.setId(o1a.c1);
                        oneMeButton2.setAppearance(s0a.c);
                        oneMeButton2.setSize(v0aVar);
                        oneMeButton2.setCustomTheme(qdaVar);
                        return oneMeButton2;
                    case 5:
                        k77[] k77VarArr6 = RecordExitBottomSheet.K0;
                        n7d n7dVar = new n7d(recordExitBottomSheet.getContext(), null);
                        n7dVar.setDisableStartIconText(true);
                        int i22 = o1a.d1;
                        n7dVar.setId(i22);
                        n7dVar.setItemId(i22);
                        Drawable drawableB = gq3.b(recordExitBottomSheet.getContext(), n1a.g0);
                        if (drawableB != null) {
                            um4.g(drawableB, -48049);
                            um4.i(drawableB, PorterDuff.Mode.SRC_IN);
                        }
                        n7dVar.setStartIcon(drawableB);
                        n7dVar.setType(d7d.b);
                        float[] fArr = new float[8];
                        for (int i32 = 0; i32 < 8; i32++) {
                            fArr[i32] = dh4.c().getDisplayMetrics().density * 16.0f;
                        }
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                        shapeDrawable.getPaint().setColor(qda.c.a.g);
                        n7dVar.setBackground(shapeDrawable);
                        n7dVar.setThemeDepended(j7d.b);
                        return n7dVar;
                    default:
                        k77[] k77VarArr7 = RecordExitBottomSheet.K0;
                        pw2 pw2Var = new pw2(recordExitBottomSheet.getContext(), null);
                        pw2Var.setId(o1a.e1);
                        pw2Var.setText(r1a.m1);
                        nte.i.b(pw2Var, yq4.b);
                        pw2Var.setTextColor(-855638017);
                        t97 t97Var = recordExitBottomSheet.C0;
                        xy6.g((StateListDrawable) t97Var.getValue(), qdaVar);
                        pw2Var.setButtonDrawable((StateListDrawable) t97Var.getValue());
                        pw2Var.setChecked(false);
                        pw2Var.setVisibility(8);
                        pw2Var.setPaddingBetweenCheckbox(a24.X(8 * dh4.c().getDisplayMetrics().density));
                        return pw2Var;
                }
            }
        });
        final int i4 = 3;
        this.G0 = binding(new s16(this) { // from class: x4c
            public final /* synthetic */ RecordExitBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                v0a v0aVar = v0a.c;
                qda qdaVar = qda.a;
                RecordExitBottomSheet recordExitBottomSheet = this.b;
                switch (i4) {
                    case 0:
                        k77[] k77VarArr = RecordExitBottomSheet.K0;
                        return xy6.n(recordExitBottomSheet.getContext());
                    case 1:
                        k77[] k77VarArr2 = RecordExitBottomSheet.K0;
                        TextView textView = new TextView(recordExitBottomSheet.getContext());
                        textView.setId(o1a.g1);
                        nte.c.b(textView, yq4.b);
                        textView.setTextColor(-855638017);
                        textView.setGravity(17);
                        textView.setPadding(0, a24.X(24 * dh4.c().getDisplayMetrics().density), 0, 0);
                        return textView;
                    case 2:
                        k77[] k77VarArr3 = RecordExitBottomSheet.K0;
                        TextView textView2 = new TextView(recordExitBottomSheet.getContext());
                        textView2.setId(o1a.f1);
                        nte.o.b(textView2, yq4.b);
                        textView2.setTextColor(1895825407);
                        textView2.setGravity(17);
                        return textView2;
                    case 3:
                        k77[] k77VarArr4 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton.setId(o1a.b1);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0aVar);
                        oneMeButton.setCustomTheme(qdaVar);
                        return oneMeButton;
                    case 4:
                        k77[] k77VarArr5 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton2 = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton2.setId(o1a.c1);
                        oneMeButton2.setAppearance(s0a.c);
                        oneMeButton2.setSize(v0aVar);
                        oneMeButton2.setCustomTheme(qdaVar);
                        return oneMeButton2;
                    case 5:
                        k77[] k77VarArr6 = RecordExitBottomSheet.K0;
                        n7d n7dVar = new n7d(recordExitBottomSheet.getContext(), null);
                        n7dVar.setDisableStartIconText(true);
                        int i22 = o1a.d1;
                        n7dVar.setId(i22);
                        n7dVar.setItemId(i22);
                        Drawable drawableB = gq3.b(recordExitBottomSheet.getContext(), n1a.g0);
                        if (drawableB != null) {
                            um4.g(drawableB, -48049);
                            um4.i(drawableB, PorterDuff.Mode.SRC_IN);
                        }
                        n7dVar.setStartIcon(drawableB);
                        n7dVar.setType(d7d.b);
                        float[] fArr = new float[8];
                        for (int i32 = 0; i32 < 8; i32++) {
                            fArr[i32] = dh4.c().getDisplayMetrics().density * 16.0f;
                        }
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                        shapeDrawable.getPaint().setColor(qda.c.a.g);
                        n7dVar.setBackground(shapeDrawable);
                        n7dVar.setThemeDepended(j7d.b);
                        return n7dVar;
                    default:
                        k77[] k77VarArr7 = RecordExitBottomSheet.K0;
                        pw2 pw2Var = new pw2(recordExitBottomSheet.getContext(), null);
                        pw2Var.setId(o1a.e1);
                        pw2Var.setText(r1a.m1);
                        nte.i.b(pw2Var, yq4.b);
                        pw2Var.setTextColor(-855638017);
                        t97 t97Var = recordExitBottomSheet.C0;
                        xy6.g((StateListDrawable) t97Var.getValue(), qdaVar);
                        pw2Var.setButtonDrawable((StateListDrawable) t97Var.getValue());
                        pw2Var.setChecked(false);
                        pw2Var.setVisibility(8);
                        pw2Var.setPaddingBetweenCheckbox(a24.X(8 * dh4.c().getDisplayMetrics().density));
                        return pw2Var;
                }
            }
        });
        final int i5 = 4;
        this.H0 = binding(new s16(this) { // from class: x4c
            public final /* synthetic */ RecordExitBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                v0a v0aVar = v0a.c;
                qda qdaVar = qda.a;
                RecordExitBottomSheet recordExitBottomSheet = this.b;
                switch (i5) {
                    case 0:
                        k77[] k77VarArr = RecordExitBottomSheet.K0;
                        return xy6.n(recordExitBottomSheet.getContext());
                    case 1:
                        k77[] k77VarArr2 = RecordExitBottomSheet.K0;
                        TextView textView = new TextView(recordExitBottomSheet.getContext());
                        textView.setId(o1a.g1);
                        nte.c.b(textView, yq4.b);
                        textView.setTextColor(-855638017);
                        textView.setGravity(17);
                        textView.setPadding(0, a24.X(24 * dh4.c().getDisplayMetrics().density), 0, 0);
                        return textView;
                    case 2:
                        k77[] k77VarArr3 = RecordExitBottomSheet.K0;
                        TextView textView2 = new TextView(recordExitBottomSheet.getContext());
                        textView2.setId(o1a.f1);
                        nte.o.b(textView2, yq4.b);
                        textView2.setTextColor(1895825407);
                        textView2.setGravity(17);
                        return textView2;
                    case 3:
                        k77[] k77VarArr4 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton.setId(o1a.b1);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0aVar);
                        oneMeButton.setCustomTheme(qdaVar);
                        return oneMeButton;
                    case 4:
                        k77[] k77VarArr5 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton2 = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton2.setId(o1a.c1);
                        oneMeButton2.setAppearance(s0a.c);
                        oneMeButton2.setSize(v0aVar);
                        oneMeButton2.setCustomTheme(qdaVar);
                        return oneMeButton2;
                    case 5:
                        k77[] k77VarArr6 = RecordExitBottomSheet.K0;
                        n7d n7dVar = new n7d(recordExitBottomSheet.getContext(), null);
                        n7dVar.setDisableStartIconText(true);
                        int i22 = o1a.d1;
                        n7dVar.setId(i22);
                        n7dVar.setItemId(i22);
                        Drawable drawableB = gq3.b(recordExitBottomSheet.getContext(), n1a.g0);
                        if (drawableB != null) {
                            um4.g(drawableB, -48049);
                            um4.i(drawableB, PorterDuff.Mode.SRC_IN);
                        }
                        n7dVar.setStartIcon(drawableB);
                        n7dVar.setType(d7d.b);
                        float[] fArr = new float[8];
                        for (int i32 = 0; i32 < 8; i32++) {
                            fArr[i32] = dh4.c().getDisplayMetrics().density * 16.0f;
                        }
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                        shapeDrawable.getPaint().setColor(qda.c.a.g);
                        n7dVar.setBackground(shapeDrawable);
                        n7dVar.setThemeDepended(j7d.b);
                        return n7dVar;
                    default:
                        k77[] k77VarArr7 = RecordExitBottomSheet.K0;
                        pw2 pw2Var = new pw2(recordExitBottomSheet.getContext(), null);
                        pw2Var.setId(o1a.e1);
                        pw2Var.setText(r1a.m1);
                        nte.i.b(pw2Var, yq4.b);
                        pw2Var.setTextColor(-855638017);
                        t97 t97Var = recordExitBottomSheet.C0;
                        xy6.g((StateListDrawable) t97Var.getValue(), qdaVar);
                        pw2Var.setButtonDrawable((StateListDrawable) t97Var.getValue());
                        pw2Var.setChecked(false);
                        pw2Var.setVisibility(8);
                        pw2Var.setPaddingBetweenCheckbox(a24.X(8 * dh4.c().getDisplayMetrics().density));
                        return pw2Var;
                }
            }
        });
        final int i6 = 5;
        this.I0 = binding(new s16(this) { // from class: x4c
            public final /* synthetic */ RecordExitBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                v0a v0aVar = v0a.c;
                qda qdaVar = qda.a;
                RecordExitBottomSheet recordExitBottomSheet = this.b;
                switch (i6) {
                    case 0:
                        k77[] k77VarArr = RecordExitBottomSheet.K0;
                        return xy6.n(recordExitBottomSheet.getContext());
                    case 1:
                        k77[] k77VarArr2 = RecordExitBottomSheet.K0;
                        TextView textView = new TextView(recordExitBottomSheet.getContext());
                        textView.setId(o1a.g1);
                        nte.c.b(textView, yq4.b);
                        textView.setTextColor(-855638017);
                        textView.setGravity(17);
                        textView.setPadding(0, a24.X(24 * dh4.c().getDisplayMetrics().density), 0, 0);
                        return textView;
                    case 2:
                        k77[] k77VarArr3 = RecordExitBottomSheet.K0;
                        TextView textView2 = new TextView(recordExitBottomSheet.getContext());
                        textView2.setId(o1a.f1);
                        nte.o.b(textView2, yq4.b);
                        textView2.setTextColor(1895825407);
                        textView2.setGravity(17);
                        return textView2;
                    case 3:
                        k77[] k77VarArr4 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton.setId(o1a.b1);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0aVar);
                        oneMeButton.setCustomTheme(qdaVar);
                        return oneMeButton;
                    case 4:
                        k77[] k77VarArr5 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton2 = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton2.setId(o1a.c1);
                        oneMeButton2.setAppearance(s0a.c);
                        oneMeButton2.setSize(v0aVar);
                        oneMeButton2.setCustomTheme(qdaVar);
                        return oneMeButton2;
                    case 5:
                        k77[] k77VarArr6 = RecordExitBottomSheet.K0;
                        n7d n7dVar = new n7d(recordExitBottomSheet.getContext(), null);
                        n7dVar.setDisableStartIconText(true);
                        int i22 = o1a.d1;
                        n7dVar.setId(i22);
                        n7dVar.setItemId(i22);
                        Drawable drawableB = gq3.b(recordExitBottomSheet.getContext(), n1a.g0);
                        if (drawableB != null) {
                            um4.g(drawableB, -48049);
                            um4.i(drawableB, PorterDuff.Mode.SRC_IN);
                        }
                        n7dVar.setStartIcon(drawableB);
                        n7dVar.setType(d7d.b);
                        float[] fArr = new float[8];
                        for (int i32 = 0; i32 < 8; i32++) {
                            fArr[i32] = dh4.c().getDisplayMetrics().density * 16.0f;
                        }
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                        shapeDrawable.getPaint().setColor(qda.c.a.g);
                        n7dVar.setBackground(shapeDrawable);
                        n7dVar.setThemeDepended(j7d.b);
                        return n7dVar;
                    default:
                        k77[] k77VarArr7 = RecordExitBottomSheet.K0;
                        pw2 pw2Var = new pw2(recordExitBottomSheet.getContext(), null);
                        pw2Var.setId(o1a.e1);
                        pw2Var.setText(r1a.m1);
                        nte.i.b(pw2Var, yq4.b);
                        pw2Var.setTextColor(-855638017);
                        t97 t97Var = recordExitBottomSheet.C0;
                        xy6.g((StateListDrawable) t97Var.getValue(), qdaVar);
                        pw2Var.setButtonDrawable((StateListDrawable) t97Var.getValue());
                        pw2Var.setChecked(false);
                        pw2Var.setVisibility(8);
                        pw2Var.setPaddingBetweenCheckbox(a24.X(8 * dh4.c().getDisplayMetrics().density));
                        return pw2Var;
                }
            }
        });
        final int i7 = 6;
        this.J0 = binding(new s16(this) { // from class: x4c
            public final /* synthetic */ RecordExitBottomSheet b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                v0a v0aVar = v0a.c;
                qda qdaVar = qda.a;
                RecordExitBottomSheet recordExitBottomSheet = this.b;
                switch (i7) {
                    case 0:
                        k77[] k77VarArr = RecordExitBottomSheet.K0;
                        return xy6.n(recordExitBottomSheet.getContext());
                    case 1:
                        k77[] k77VarArr2 = RecordExitBottomSheet.K0;
                        TextView textView = new TextView(recordExitBottomSheet.getContext());
                        textView.setId(o1a.g1);
                        nte.c.b(textView, yq4.b);
                        textView.setTextColor(-855638017);
                        textView.setGravity(17);
                        textView.setPadding(0, a24.X(24 * dh4.c().getDisplayMetrics().density), 0, 0);
                        return textView;
                    case 2:
                        k77[] k77VarArr3 = RecordExitBottomSheet.K0;
                        TextView textView2 = new TextView(recordExitBottomSheet.getContext());
                        textView2.setId(o1a.f1);
                        nte.o.b(textView2, yq4.b);
                        textView2.setTextColor(1895825407);
                        textView2.setGravity(17);
                        return textView2;
                    case 3:
                        k77[] k77VarArr4 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton.setId(o1a.b1);
                        oneMeButton.setAppearance(s0a.b);
                        oneMeButton.setSize(v0aVar);
                        oneMeButton.setCustomTheme(qdaVar);
                        return oneMeButton;
                    case 4:
                        k77[] k77VarArr5 = RecordExitBottomSheet.K0;
                        OneMeButton oneMeButton2 = new OneMeButton(recordExitBottomSheet.getContext(), null);
                        oneMeButton2.setId(o1a.c1);
                        oneMeButton2.setAppearance(s0a.c);
                        oneMeButton2.setSize(v0aVar);
                        oneMeButton2.setCustomTheme(qdaVar);
                        return oneMeButton2;
                    case 5:
                        k77[] k77VarArr6 = RecordExitBottomSheet.K0;
                        n7d n7dVar = new n7d(recordExitBottomSheet.getContext(), null);
                        n7dVar.setDisableStartIconText(true);
                        int i22 = o1a.d1;
                        n7dVar.setId(i22);
                        n7dVar.setItemId(i22);
                        Drawable drawableB = gq3.b(recordExitBottomSheet.getContext(), n1a.g0);
                        if (drawableB != null) {
                            um4.g(drawableB, -48049);
                            um4.i(drawableB, PorterDuff.Mode.SRC_IN);
                        }
                        n7dVar.setStartIcon(drawableB);
                        n7dVar.setType(d7d.b);
                        float[] fArr = new float[8];
                        for (int i32 = 0; i32 < 8; i32++) {
                            fArr[i32] = dh4.c().getDisplayMetrics().density * 16.0f;
                        }
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                        shapeDrawable.getPaint().setColor(qda.c.a.g);
                        n7dVar.setBackground(shapeDrawable);
                        n7dVar.setThemeDepended(j7d.b);
                        return n7dVar;
                    default:
                        k77[] k77VarArr7 = RecordExitBottomSheet.K0;
                        pw2 pw2Var = new pw2(recordExitBottomSheet.getContext(), null);
                        pw2Var.setId(o1a.e1);
                        pw2Var.setText(r1a.m1);
                        nte.i.b(pw2Var, yq4.b);
                        pw2Var.setTextColor(-855638017);
                        t97 t97Var = recordExitBottomSheet.C0;
                        xy6.g((StateListDrawable) t97Var.getValue(), qdaVar);
                        pw2Var.setButtonDrawable((StateListDrawable) t97Var.getValue());
                        pw2Var.setChecked(false);
                        pw2Var.setVisibility(8);
                        pw2Var.setPaddingBetweenCheckbox(a24.X(8 * dh4.c().getDisplayMetrics().density));
                        return pw2Var;
                }
            }
        });
    }

    public final OneMeButton A0() {
        k77 k77Var = K0[2];
        return (OneMeButton) this.G0.getValue();
    }

    public final OneMeButton B0() {
        k77 k77Var = K0[3];
        return (OneMeButton) this.H0.getValue();
    }

    public final n7d C0() {
        k77 k77Var = K0[4];
        return (n7d) this.I0.getValue();
    }

    public final TextView D0() {
        k77 k77Var = K0[1];
        return (TextView) this.F0.getValue();
    }

    public final TextView E0() {
        k77 k77Var = K0[0];
        return (TextView) this.E0.getValue();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t97 t97Var = this.D0;
        l05 l05Var = ((h5c) t97Var.getValue()).y0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new z4c(null, this), 5), getViewLifecycleScope());
        if (((h5c) t97Var.getValue()).b == y4c.b) {
            ez3.N(new ck5(wx3.e(((h5c) t97Var.getValue()).x0, getViewLifecycleOwner().R(), ob7Var), new a5c(null, this), 5), getViewLifecycleScope());
        }
        ez3.N(new ck5(wx3.e(new ik5(((h5c) t97Var.getValue()).w0, 2), getViewLifecycleOwner().R(), ob7Var), new b5c(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final pda p0() {
        return qda.a;
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        constraintLayout.addView(E0(), -1, -2);
        constraintLayout.addView(D0(), -1, -2);
        constraintLayout.addView(C0(), -1, -2);
        constraintLayout.addView(A0(), 0, -2);
        constraintLayout.addView(B0(), 0, -2);
        constraintLayout.addView(z0(), 0, -2);
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = E0().getId();
        bf3VarP.d(id, 3, 0, 3);
        hr1.q(16, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id, 4));
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 4, D0().getId(), 3);
        bf3VarP.g(id).d.W = 2;
        int id2 = D0().getId();
        bf3VarP.d(id2, 3, E0().getId(), 4);
        float f = 4;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id2, 4));
        bf3VarP.d(id2, 7, 0, 7);
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 4, C0().getId(), 3);
        int id3 = C0().getId();
        bf3VarP.d(id3, 3, D0().getId(), 4);
        hr1.q(22, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 7, 0, 7);
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 4, z0().getId(), 3);
        int id4 = z0().getId();
        bf3VarP.d(id4, 3, C0().getId(), 4);
        float f2 = 12;
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id4, 4));
        bf3VarP.d(id4, 7, 0, 7);
        hr1.q(f2, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id4, 4));
        bf3VarP.d(id4, 6, 0, 6);
        new hw9(bf3VarP, 6, id4, 4).e(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id4, 4, A0().getId(), 3);
        int id5 = A0().getId();
        bf3VarP.d(id5, 3, z0().getId(), 4);
        new hw9(bf3VarP, 3, id5, 4).e(a24.X(24 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id5, 7, B0().getId(), 6);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id5, 4));
        bf3VarP.d(id5, 6, 0, 6);
        bf3VarP.d(id5, 4, 0, 3);
        int id6 = B0().getId();
        bf3VarP.d(id6, 3, A0().getId(), 3);
        bf3VarP.d(id6, 7, 0, 7);
        bf3VarP.d(id6, 6, A0().getId(), 7);
        new hw9(bf3VarP, 6, id6, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id6, 4, A0().getId(), 4);
        bf3VarP.a(constraintLayout);
        return constraintLayout;
    }

    public final pw2 z0() {
        k77 k77Var = K0[5];
        return (pw2) this.J0.getValue();
    }

    public /* synthetic */ RecordExitBottomSheet(y4c y4cVar, Boolean bool, int i, x54 x54Var) {
        this(y4cVar, (i & 2) != 0 ? null : bool);
    }

    public RecordExitBottomSheet(y4c y4cVar, Boolean bool) {
        Bundle bundle = new Bundle();
        bundle.putString("open_type", y4cVar.name());
        if (bool != null) {
            bundle.putBoolean("admin_record_settings", bool.booleanValue());
        }
        this(bundle);
    }
}
