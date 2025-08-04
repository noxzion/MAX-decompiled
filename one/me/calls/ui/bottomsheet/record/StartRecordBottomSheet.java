package one.me.calls.ui.bottomsheet.record;

import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.aj1;
import defpackage.bm3;
import defpackage.dh4;
import defpackage.eu3;
import defpackage.fye;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.kh3;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mqd;
import defpackage.nte;
import defpackage.o1a;
import defpackage.p7d;
import defpackage.pda;
import defpackage.phc;
import defpackage.qda;
import defpackage.r1a;
import defpackage.s0a;
import defpackage.t97;
import defpackage.u0a;
import defpackage.u5b;
import defpackage.u81;
import defpackage.v0a;
import defpackage.wia;
import defpackage.x54;
import defpackage.y11;
import defpackage.ypd;
import defpackage.yq4;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/calls/ui/bottomsheet/record/StartRecordBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class StartRecordBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] E0;
    public final t97 C0;
    public final t97 D0;

    static {
        khb khbVar = new khb(StartRecordBottomSheet.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;", 0);
        m7c.a.getClass();
        E0 = new k77[]{khbVar};
    }

    public StartRecordBottomSheet(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget, one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        bm3.p(this);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final pda p0() {
        return qda.a;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void t0() {
        bm3.p(this);
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setId(o1a.m1);
        nte.c.b(textView, yq4.b);
        qda qdaVar = qda.a;
        textView.setTextColor(-855638017);
        textView.setGravity(17);
        float f = 24;
        textView.setPadding(0, a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(20 * dh4.c().getDisplayMetrics().density));
        textView.setText(r1a.z1);
        EditText editText = new EditText(linearLayout.getContext());
        editText.setId(o1a.j1);
        nte.k.b(editText, yq4.b);
        editText.setHintTextColor(1895825407);
        editText.setTextColor(-855638017);
        float f2 = 16;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f2);
        editText.setPadding(iX, iX, iX, iX);
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        editText.setInputType(524288);
        y11 y11Var = ((u81) ((mqd) this.D0.getValue()).b.G0.a.getValue()).f;
        editText.setHint(y11Var != null ? y11Var.b : null);
        editText.setClipToOutline(true);
        editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(250)});
        editText.setOutlineProvider(new eu3(a24.X(dh4.c().getDisplayMetrics().density * f2)));
        editText.setBackgroundColor(qda.c.a.h);
        kh3 kh3Var = new kh3(linearLayout.getContext(), null);
        kh3Var.setId(o1a.k1);
        kh3Var.setPadding(0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0, a24.X(f * dh4.c().getDisplayMetrics().density));
        kh3Var.setName(r1a.v1);
        kh3Var.setMessage(kh3Var.getContext().getString(r1a.u1));
        kh3Var.setCustomTheme(qdaVar);
        kh3Var.O(0L, "", fye.c(phc.T1).toString());
        OneMeButton oneMeButton = new OneMeButton(linearLayout.getContext(), null);
        oneMeButton.setId(o1a.l1);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setCustomTheme(qdaVar);
        oneMeButton.setText(r1a.y1);
        a24.Z(oneMeButton, 300L, new p7d(this, 5, editText));
        linearLayout.addView(textView, -1, -2);
        linearLayout.addView(editText, -1, -2);
        linearLayout.addView(kh3Var, -1, -2);
        linearLayout.addView(oneMeButton, -1, -2);
        return linearLayout;
    }

    public StartRecordBottomSheet(Bundle bundle) {
        super(bundle);
        jr jrVar = new jr(inc.class, new inc("default"), Widget.ARG_SCOPE_ID);
        k77 k77Var = E0[0];
        this.C0 = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, aj1.class, null);
        this.D0 = createViewModelLazy(mqd.class, new ypd(2, new u5b(25, this)));
    }
}
