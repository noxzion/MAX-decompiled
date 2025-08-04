package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;

/* loaded from: classes.dex */
public final class el1 extends ConstraintLayout {
    public final r7e K0;
    public final dgc L0;
    public final dgc M0;
    public final AppCompatTextView N0;
    public final AppCompatTextView O0;
    public gl1 P0;
    public raf Q0;
    public Integer R0;

    public el1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K0 = new r7e(new di1(9));
        setLayoutParams(new re3(-1, -2));
        dgc dgcVar = new dgc(context, null);
        dgcVar.setId(uob.call_collapsing);
        dgcVar.y(cnb.ic_chevron_down_24, -855638017);
        dgcVar.setAccessibility(Integer.valueOf(ftb.call_collapsing_accessibility));
        yfc yfcVar = yfc.a;
        dgcVar.setMode(yfcVar);
        final int i = 0;
        dgcVar.setListener(new agc(this) { // from class: cl1
            public final /* synthetic */ el1 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                el1 el1Var = this.b;
                switch (i) {
                    case 0:
                        gl1 gl1Var = el1Var.P0;
                        if (gl1Var != null) {
                            k77[] k77VarArr = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var).b).m0().b.Q0, eh1.C);
                            break;
                        }
                        break;
                    case 1:
                        el1.w(el1Var);
                        break;
                    default:
                        gl1 gl1Var2 = el1Var.P0;
                        if (gl1Var2 != null) {
                            k77[] k77VarArr2 = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var2).b).m0().b.Q0, sh1.C);
                            break;
                        }
                        break;
                }
            }
        });
        float f = 40;
        dgcVar.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        float f2 = 3;
        dgcVar.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f2));
        dgcVar.setLayoutParams(new re3(-2, -2));
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setId(uob.call_name);
        appCompatTextView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        appCompatTextView.setEllipsize(truncateAt);
        appCompatTextView.setMaxLines(1);
        nge ngeVar = nte.n;
        ngeVar.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(-1);
        appCompatTextView.setVisibility(8);
        this.N0 = appCompatTextView;
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context, null);
        appCompatTextView2.setId(uob.call_status);
        appCompatTextView2.setEllipsize(truncateAt);
        appCompatTextView2.setMaxLines(1);
        appCompatTextView2.setGravity(17);
        ngeVar.b(appCompatTextView2, yq4.b);
        appCompatTextView2.setTextColor(-1);
        appCompatTextView2.setVisibility(8);
        this.O0 = appCompatTextView2;
        dgc dgcVar2 = new dgc(context, null);
        dgcVar2.setId(uob.call_mode);
        dgcVar2.y(cnb.ic_call_mode_default_18, -855638017);
        dgcVar2.setMode(yfcVar);
        float f3 = 4;
        dgcVar2.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f3));
        dgcVar2.setAccessibility(Integer.valueOf(ftb.call_video_mode_accessibility));
        final int i2 = 1;
        dgcVar2.setListener(new agc(this) { // from class: cl1
            public final /* synthetic */ el1 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                el1 el1Var = this.b;
                switch (i2) {
                    case 0:
                        gl1 gl1Var = el1Var.P0;
                        if (gl1Var != null) {
                            k77[] k77VarArr = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var).b).m0().b.Q0, eh1.C);
                            break;
                        }
                        break;
                    case 1:
                        el1.w(el1Var);
                        break;
                    default:
                        gl1 gl1Var2 = el1Var.P0;
                        if (gl1Var2 != null) {
                            k77[] k77VarArr2 = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var2).b).m0().b.Q0, sh1.C);
                            break;
                        }
                        break;
                }
            }
        });
        dgcVar2.setVisibility(4);
        dgcVar2.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        dgcVar2.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f2));
        dgcVar2.setLayoutParams(new re3(-2, -2));
        this.M0 = dgcVar2;
        dgc dgcVar3 = new dgc(context, null);
        dgcVar3.setId(uob.call_add_member);
        dgcVar3.y(cnb.ic_add_user_18, -855638017);
        dgcVar3.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f3));
        dgcVar3.setAccessibility(Integer.valueOf(ftb.call_member_add_accessibility));
        dgcVar3.setTextColor(-1);
        dgcVar3.setMode(yfcVar);
        final int i3 = 2;
        dgcVar3.setListener(new agc(this) { // from class: cl1
            public final /* synthetic */ el1 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                el1 el1Var = this.b;
                switch (i3) {
                    case 0:
                        gl1 gl1Var = el1Var.P0;
                        if (gl1Var != null) {
                            k77[] k77VarArr = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var).b).m0().b.Q0, eh1.C);
                            break;
                        }
                        break;
                    case 1:
                        el1.w(el1Var);
                        break;
                    default:
                        gl1 gl1Var2 = el1Var.P0;
                        if (gl1Var2 != null) {
                            k77[] k77VarArr2 = CallTopPanelWidget.o;
                            taf.o(((CallTopPanelWidget) ((lhd) gl1Var2).b).m0().b.Q0, sh1.C);
                            break;
                        }
                        break;
                }
            }
        });
        dgcVar3.setMinWidth(a24.X(dh4.c().getDisplayMetrics().density * f));
        dgcVar3.setShape(xfc.b);
        dgcVar3.setVisibility(4);
        dgcVar3.setButtonPadding(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        dgcVar3.setImageSize(new zfc(-2, a24.X(dh4.c().getDisplayMetrics().density * f)));
        dgcVar3.setLayoutParams(new re3(-2, -2));
        this.L0 = dgcVar3;
        addView(dgcVar);
        addView(appCompatTextView, 0, -2);
        addView(appCompatTextView2, -2, -2);
        addView(dgcVar2);
        addView(dgcVar3);
        bf3 bf3VarP = a06.p(this);
        int id = dgcVar.getId();
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, 0, 3);
        int id2 = appCompatTextView.getId();
        bf3VarP.d(id2, 7, dgcVar2.getId(), 6);
        new hw9(bf3VarP, 7, id2, 4).e(a24.X(8 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id2, 6, dgcVar.getId(), 7);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id2, 4));
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.g(id2).d.l0 = true;
        int id3 = appCompatTextView2.getId();
        bf3VarP.d(id3, 7, appCompatTextView.getId(), 7);
        bf3VarP.d(id3, 6, appCompatTextView.getId(), 6);
        bf3VarP.d(id3, 3, appCompatTextView.getId(), 4);
        new hw9(bf3VarP, 3, id3, 4).e(a24.X(2 * dh4.c().getDisplayMetrics().density));
        int id4 = dgcVar2.getId();
        bf3VarP.d(id4, 7, dgcVar3.getId(), 6);
        new hw9(bf3VarP, 7, id4, 4).e(a24.X(f3 * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id4, 6, appCompatTextView.getId(), 7);
        bf3VarP.d(id4, 3, 0, 3);
        int id5 = dgcVar3.getId();
        bf3VarP.d(id5, 7, 0, 7);
        bf3VarP.d(id5, 3, 0, 3);
        bf3VarP.a(this);
    }

    private final int getContextHeight() {
        int measuredHeight = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i = measuredHeight + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        return i + (marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0);
    }

    private final f21 getContextMenuDelegate() {
        return (f21) this.K0.getValue();
    }

    public static void w(el1 el1Var) {
        f21 contextMenuDelegate = el1Var.getContextMenuDelegate();
        zq3 zq3VarA = contextMenuDelegate.a(el1Var.getContext(), z6.a, new j9(contextMenuDelegate, 8, el1Var));
        zq3VarA.showAtLocation(el1Var, 49, 0, el1Var.getContextHeight());
        zq3VarA.setOnDismissListener(new b01(1, el1Var));
        dgc dgcVar = el1Var.M0;
        dgcVar.setIconTint(-15987442);
        dgcVar.setMode(yfc.o);
    }

    public final void setCallTime(CharSequence charSequence) {
        AppCompatTextView appCompatTextView = this.O0;
        appCompatTextView.setText(charSequence);
        mt0.k(appCompatTextView, !(charSequence == null || h0e.c0(charSequence)), 0L, null, 6);
    }

    public final void setClickListener(gl1 gl1Var) {
        this.P0 = gl1Var;
    }

    public final void setMembers(Integer num) {
        if (hhd.f(this.R0, num)) {
            return;
        }
        this.R0 = num;
        int i = num != null ? 0 : 4;
        dgc dgcVar = this.L0;
        dgcVar.setVisibility(i);
        if (num == null) {
            return;
        }
        boolean z = num.intValue() <= 1;
        dgcVar.y(z ? cnb.ic_add_user_18 : cnb.ic_add_more_users_22, -855638017);
        Integer num2 = z ^ true ? num : null;
        dgcVar.setText(num2 == null ? "" : num2.intValue() < 1000 ? num2.toString() : num2.intValue() < 1000000 ? getContext().getString(ftb.call_opponent_thousend_size, String.valueOf(num2.intValue() / 1000)) : num2.intValue() < 100000000 ? getContext().getString(ftb.call_opponent_million_size, String.valueOf(num2.intValue() / 1000000)) : num2.toString());
        dgcVar.setAccessibility(z ? getContext().getString(ftb.call_member_add_accessibility) : String.format(getContext().getString(ftb.call_member_add_more_accessibility), Arrays.copyOf(new Object[]{num.toString()}, 1)));
    }

    public final void setMode(raf rafVar) {
        if (this.Q0 == rafVar) {
            return;
        }
        this.Q0 = rafVar;
        int i = rafVar == null ? -1 : dl1.$EnumSwitchMapping$0[rafVar.ordinal()];
        Integer numValueOf = null;
        if (i != -1) {
            if (i == 1) {
                numValueOf = Integer.valueOf(cnb.ic_call_mode_default_18);
            } else if (i == 2) {
                numValueOf = Integer.valueOf(cnb.ic_call_mode_grid_24);
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        dgc dgcVar = this.M0;
        if (numValueOf == null) {
            dgcVar.setVisibility(4);
        } else {
            dgcVar.setVisibility(0);
        }
        if (numValueOf != null) {
            dgcVar.y(numValueOf.intValue(), -855638017);
        }
    }

    public final void setTitle(CharSequence charSequence) {
        AppCompatTextView appCompatTextView = this.N0;
        if (hhd.f(appCompatTextView.getText(), charSequence)) {
            return;
        }
        appCompatTextView.setText(charSequence);
        mt0.k(appCompatTextView, !(charSequence == null || h0e.c0(charSequence)), 0L, null, 6);
    }
}
