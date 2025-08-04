package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.coroutines.Continuation;
import one.me.profile.ProfileScreen;

/* loaded from: classes2.dex */
public final class ieb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ProfileScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ieb(Continuation continuation, ProfileScreen profileScreen) {
        super(2, continuation);
        this.Y = profileScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ieb iebVar = (ieb) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        iebVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ieb iebVar = new ieb(continuation, this.Y);
        iebVar.X = obj;
        return iebVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ProfileScreen profileScreen;
        boolean z;
        wx3.H(obj);
        l5b l5bVar = (l5b) this.X;
        k77[] k77VarArr = ProfileScreen.H0;
        ProfileScreen profileScreen2 = this.Y;
        profileScreen2.o0().setRightActions(l5bVar.b ? new aea(null, new gea(l9a.g, new ty0(10, profileScreen2))) : yda.a);
        k77[] k77VarArr2 = ProfileScreen.H0;
        mz9 mz9Var = (mz9) profileScreen2.x0.T0(profileScreen2, k77VarArr2[4]);
        CharSequence charSequence = l5bVar.f;
        if (charSequence == null) {
            charSequence = "";
        }
        ub0 ub0Var = new ub0(charSequence, l5bVar.a);
        int i = mz9.O0;
        mz9Var.g(ub0Var, true);
        mz9Var.setAvatarUrls(l5bVar.c);
        mz9Var.setAlpha(l5bVar.i ? 0.4f : 1.0f);
        a24.Z(mz9Var, 300L, new jsc(11, profileScreen2));
        int i2 = 8;
        AppCompatTextView appCompatTextView = (AppCompatTextView) profileScreen2.B0.T0(profileScreen2, k77VarArr2[8]);
        mge mgeVar = l5bVar.g;
        CharSequence charSequenceA = mgeVar != null ? mgeVar.a(profileScreen2.getContext()) : null;
        boolean z2 = !(charSequenceA == null || charSequenceA.length() == 0);
        mge mgeVar2 = l5bVar.h;
        if (z2) {
            CharSequence charSequenceA2 = mgeVar2 != null ? mgeVar2.a(profileScreen2.getContext()) : null;
            if (!(charSequenceA2 == null || charSequenceA2.length() == 0)) {
                i2 = 0;
            }
        }
        appCompatTextView.setVisibility(i2);
        CharSequence charSequenceA3 = mgeVar2 != null ? mgeVar2.a(profileScreen2.getContext()) : null;
        if (!(charSequenceA3 == null || charSequenceA3.length() == 0)) {
            ((AppCompatTextView) profileScreen2.A0.T0(profileScreen2, k77VarArr2[7])).setText(charSequenceA3);
        }
        ((TextView) profileScreen2.z0.T0(profileScreen2, k77VarArr2[6])).setText(mgeVar != null ? mgeVar.a(profileScreen2.getContext()) : null);
        nea neaVarO0 = profileScreen2.o0();
        CharSequence bmdVar = l5bVar.e;
        neaVarO0.setTitle(bmdVar == null ? "" : bmdVar);
        TextView textViewN0 = profileScreen2.n0();
        boolean z3 = l5bVar.j;
        if (z3) {
            int iO = jjd.o(profileScreen2.getContext());
            ViewGroup.LayoutParams layoutParams = profileScreen2.n0().getLayoutParams();
            int marginStart = iO - (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0);
            ViewGroup.LayoutParams layoutParams2 = profileScreen2.n0().getLayoutParams();
            int marginEnd = marginStart - (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0);
            Context context = profileScreen2.getContext();
            TextPaint paint = profileScreen2.n0().getPaint();
            qq9 qq9Var = new qq9(27);
            if (bmdVar == null || bmdVar.length() == 0) {
                profileScreen = profileScreen2;
                z = z3;
                bmdVar = bmdVar != null ? bmdVar : "";
            } else {
                int iC = xy6.C(paint.getTextSize() / context.getResources().getDisplayMetrics().density);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bmdVar);
                spannableStringBuilder.append((char) 8288);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(new c1f(context, iC, false, qq9Var), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                bmd bmdVar2 = new bmd(spannableStringBuilder);
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(bmdVar2, 0, bmdVar2.length(), paint, marginEnd);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                StaticLayout staticLayoutBuild = builderObtain.setAlignment(alignment).setIncludePad(false).build();
                int iMin = Math.min(staticLayoutBuild.getLineCount() - 1, 2);
                CharSequence charSequenceSubSequence = staticLayoutBuild.getText().subSequence(staticLayoutBuild.getLineStart(0), staticLayoutBuild.getLineEnd(iMin));
                if (hhd.f(charSequenceSubSequence, bmdVar2)) {
                    profileScreen = profileScreen2;
                    z = z3;
                    bmdVar = bmdVar2;
                } else {
                    z = z3;
                    profileScreen = profileScreen2;
                    StaticLayout staticLayoutBuild2 = StaticLayout.Builder.obtain(bmdVar2, staticLayoutBuild.getLineStart(iMin), staticLayoutBuild.getLineEnd(iMin), paint, me4.p(sxe.f(iC), dh4.c().getDisplayMetrics().density, me4.p(sxe.i(iC), dh4.c().getDisplayMetrics().density, marginEnd))).setAlignment(alignment).setIncludePad(false).build();
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(h0e.m0(charSequenceSubSequence, staticLayoutBuild.getLineStart(iMin), staticLayoutBuild.getLineEnd(iMin), staticLayoutBuild2.getText().subSequence(staticLayoutBuild2.getLineStart(0), staticLayoutBuild2.getLineEnd(0) - 3)));
                    spannableStringBuilder2.append((char) 8288);
                    spannableStringBuilder2.append((CharSequence) "...");
                    spannableStringBuilder2.append((char) 8288);
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.setSpan(new c1f(context, iC, false, qq9Var), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    bmdVar = new bmd(spannableStringBuilder2);
                }
            }
        } else {
            profileScreen = profileScreen2;
            z = z3;
        }
        textViewN0.setText(bmdVar);
        ProfileScreen.l0(profileScreen, profileScreen.o0(), z);
        return jue.a;
    }
}
