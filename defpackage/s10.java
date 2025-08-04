package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class s10 extends ifb {
    public final /* synthetic */ int J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s10(View view, int i) {
        super(view);
        this.J0 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.CharSequence] */
    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        View view = this.a;
        switch (this.J0) {
            case 0:
                return;
            case 1:
                ((fk2) view).setDescription(((bcb) pg7Var).a);
                return;
            case 2:
                kh3 kh3Var = (kh3) view;
                j6b j6bVar = ((fcb) pg7Var).a;
                kh3Var.setId(Long.hashCode(j6bVar.a));
                String str = j6bVar.d;
                kh3Var.O(j6bVar.e, j6bVar.f, str != null ? str : "");
                kh3Var.setName(j6bVar.b);
                kh3Var.setMessage(j6bVar.c.a(kh3Var.getContext()));
                return;
            case 3:
                hcb hcbVar = (hcb) pg7Var;
                an3 an3Var = (an3) view;
                mge mgeVar = hcbVar.b;
                String strA = mgeVar != null ? mgeVar.a(an3Var.getContext()) : null;
                an3Var.setTitle(strA != null ? strA : "");
                an3Var.setDescription(hcbVar.a);
                return;
            case 4:
                ((TextView) view).setText("#id " + ((icb) pg7Var).a);
                return;
            case 5:
                hr1.r(pg7Var);
                throw null;
            case 6:
                wbb wbbVar = (wbb) pg7Var;
                OneMeButton oneMeButton = (OneMeButton) view;
                oneMeButton.setMode(wbbVar.c);
                oneMeButton.setSize(wbbVar.b);
                oneMeButton.setAppearance(wbbVar.o);
                oneMeButton.setText(wbbVar.a);
                return;
            case 7:
                ((n7d) view).setModelItem(new o7d(j8a.b1, 0, new lge(((lcb) pg7Var).a), null, null, null, null, null, new hge(l8a.H), 0, null, 1784));
                return;
            case 8:
                xbb xbbVar = (xbb) pg7Var;
                TextView textView = (TextView) view;
                textView.setText(xbbVar.a);
                urd.B(new f5c(xbbVar, (Continuation) null, 2), textView);
                nge ngeVar = nte.a;
                xbbVar.c.b(textView, yq4.b);
                return;
            default:
                add addVar = ((ycd) view).o;
                addVar.c = true;
                addVar.b.c();
                return;
        }
    }

    @Override // defpackage.ifb
    public void G(wwc wwcVar) {
        switch (this.J0) {
            case 1:
                ((fk2) this.a).setListener(new nfc(9, wwcVar));
                break;
            case 3:
                ((an3) this.a).setListener(new u5g(10, wwcVar));
                break;
        }
    }

    @Override // defpackage.ifb
    public void H(View.OnClickListener onClickListener) {
        switch (this.J0) {
            case 0:
                a24.Z(this.a, 300L, onClickListener);
                break;
            case 2:
                a24.Z(this.a, 300L, onClickListener);
                break;
            case 4:
                a24.Z((TextView) this.a, 300L, onClickListener);
                break;
            case 5:
                a24.Z((TextView) this.a, 300L, onClickListener);
                break;
            case 6:
                a24.Z(this.a, 300L, onClickListener);
                break;
            case 7:
                a24.Z(this.a, 300L, onClickListener);
                break;
        }
    }

    @Override // defpackage.ifb
    public void I(View.OnLongClickListener onLongClickListener) {
        switch (this.J0) {
            case 2:
                ((kh3) this.a).setOnLongClickListener(onLongClickListener);
                break;
            case 7:
                ((n7d) this.a).setOnLongClickListener(onLongClickListener);
                break;
        }
    }

    public s10(Context context) {
        this.J0 = 8;
        TextView textView = new TextView(context);
        super(textView);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }
}
