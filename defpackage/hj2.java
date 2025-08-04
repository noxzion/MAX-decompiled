package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class hj2 implements syd {
    public final /* synthetic */ int a;
    public final u16 b;

    public /* synthetic */ hj2(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    @Override // defpackage.syd
    public final Object a(int i) {
        switch (this.a) {
            case 0:
                if (i < 0) {
                    return null;
                }
                return (CharSequence) this.b.invoke(Integer.valueOf(i));
            case 1:
                if (i < 0) {
                    return null;
                }
                return (CharSequence) this.b.invoke(Integer.valueOf(i));
            case 2:
                if (i < 0) {
                    return null;
                }
                return (CharSequence) this.b.invoke(Integer.valueOf(i));
            case 3:
                if (i < 0) {
                    return null;
                }
                return (CharSequence) this.b.invoke(Integer.valueOf(i));
            case 4:
                return d(i);
            default:
                if (i < 0) {
                    return null;
                }
                return (CharSequence) this.b.invoke(Integer.valueOf(i));
        }
    }

    @Override // defpackage.syd
    public final myd b(ViewGroup viewGroup) {
        switch (this.a) {
            case 0:
                return new gj2(new TextView(viewGroup.getContext()));
            case 1:
                return new ew2(new TextView(viewGroup.getContext()));
            case 2:
                return new gp3(new AppCompatTextView(viewGroup.getContext(), null));
            case 3:
                return new a17(new AppCompatTextView(viewGroup.getContext(), null));
            case 4:
                return new eb7(new AppCompatTextView(viewGroup.getContext(), null, 0));
            default:
                FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                frameLayout.addView(new AppCompatTextView(viewGroup.getContext(), null));
                return new o0c(frameLayout);
        }
    }

    @Override // defpackage.syd
    public final void c(myd mydVar, int i) {
        switch (this.a) {
            case 0:
                ((gj2) mydVar).o.setText((CharSequence) a(i));
                break;
            case 1:
                ((ew2) mydVar).o.setText((CharSequence) a(i));
                break;
            case 2:
                ((gp3) mydVar).o.setText((CharSequence) a(i));
                break;
            case 3:
                ((a17) mydVar).o.setText((CharSequence) a(i));
                break;
            case 4:
                Character chD = d(i);
                TextView textView = ((eb7) mydVar).o;
                if (chD == null) {
                    textView.setText((CharSequence) null);
                    break;
                } else {
                    textView.setText(new char[]{chD.charValue()}, 0, 1);
                    break;
                }
            default:
                CharSequence charSequence = (CharSequence) a(i);
                TextView textView2 = ((o0c) mydVar).o;
                textView2.setText(charSequence);
                textView2.setTextSize(1, 14.0f);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Character d(int r2) {
        /*
            r1 = this;
            r0 = 0
            if (r2 >= 0) goto L4
            return r0
        L4:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            u16 r1 = r1.b
            java.lang.Object r1 = r1.invoke(r2)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 != 0) goto L13
            return r0
        L13:
            int r2 = r1.length()
            if (r2 != 0) goto L1b
            r1 = r0
            goto L24
        L1b:
            r2 = 0
            char r1 = r1.charAt(r2)
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
        L24:
            if (r1 == 0) goto L3c
            char r2 = r1.charValue()
            boolean r2 = java.lang.Character.isLetter(r2)
            if (r2 == 0) goto L31
            r0 = r1
        L31:
            if (r0 == 0) goto L3c
            char r1 = r0.charValue()
            char r1 = java.lang.Character.toUpperCase(r1)
            goto L3e
        L3c:
            r1 = 35
        L3e:
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj2.d(int):java.lang.Character");
    }
}
