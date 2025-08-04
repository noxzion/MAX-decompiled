package defpackage;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class seb extends jgd {
    public final reb X;
    public final wwc Y;

    public seb(ExecutorService executorService, reb rebVar) {
        super(executorService);
        this.X = rebVar;
        this.Y = new wwc(20, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARN: Type inference failed for: r3v10, types: [peb] */
    /* JADX WARN: Type inference failed for: r6v0, types: [chd, ifb] */
    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(defpackage.ifb r6, final int r7) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.r(ifb, int):void");
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        return ((ncb) ((pg7) C(i))).getL0();
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int i2 = 536870911 & i;
        if (kjd.p(i2, 1)) {
            f1a f1aVar = new f1a(viewGroup.getContext());
            g1a g1aVar = new g1a(f1aVar);
            f1aVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return g1aVar;
        }
        Continuation continuation = null;
        if (kjd.p(i2, 2)) {
            OneMeButton oneMeButton = new OneMeButton(viewGroup.getContext(), null);
            s10 s10Var = new s10(oneMeButton, 6);
            oneMeButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return s10Var;
        }
        if (kjd.p(i2, 4)) {
            return new s10(viewGroup.getContext());
        }
        if (kjd.p(i2, 65536)) {
            return new s10(new an3(viewGroup.getContext()), 3);
        }
        if (kjd.p(i2, 8)) {
            return new s10(new fk2(viewGroup.getContext()), 1);
        }
        if (kjd.p(i2, 16)) {
            n7d n7dVar = new n7d(viewGroup.getContext(), null);
            s10 s10Var2 = new s10(n7dVar, 7);
            n7dVar.setId(j8a.b1);
            return s10Var2;
        }
        if (kjd.p(i2, 4096)) {
            TextView textView = new TextView(viewGroup.getContext());
            s10 s10Var3 = new s10(textView, 4);
            s10Var3.F();
            textView.setId(j8a.z);
            textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            textView.setGravity(16);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            nte.k.b(textView, yq4.b);
            urd.B(new y9(3, null, 11), textView);
            return s10Var3;
        }
        if (kjd.p(i2, 32)) {
            TextView textView2 = new TextView(viewGroup.getContext());
            s10 s10Var4 = new s10(textView2, 5);
            s10Var4.F();
            textView2.setId(j8a.T);
            textView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            textView2.setTextAlignment(5);
            textView2.setMaxLines(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            nte.k.b(textView2, yq4.b);
            Drawable drawableB = gq3.b(textView2.getContext(), phc.V1);
            float f = 20;
            drawableB.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
            textView2.setCompoundDrawablePadding(a24.X(4 * dh4.c().getDisplayMetrics().density));
            textView2.setCompoundDrawablesRelative(null, null, drawableB, null);
            urd.B(new c3(drawableB, continuation, 14), textView2);
            return s10Var4;
        }
        if (kjd.p(i2, 32768)) {
            return new f12(new d12(viewGroup.getContext()));
        }
        if (kjd.p(i2, 64)) {
            return new dc(viewGroup.getContext(), 0);
        }
        if (kjd.p(i2, 256)) {
            n7d n7dVar2 = new n7d(viewGroup.getContext(), null);
            s10 s10Var5 = new s10(n7dVar2, 0);
            n7dVar2.setModelItem(new o7d(256, 0, new hge(l8a.i), null, new hge(l8a.j), Integer.valueOf(phc.h1), w6d.a, null, null, 0, null, 1800));
            return s10Var5;
        }
        if (kjd.p(i2, 128)) {
            return new dc(viewGroup.getContext(), 1);
        }
        if (kjd.p(i2, 512)) {
            kh3 kh3Var = new kh3(viewGroup.getContext(), null);
            s10 s10Var6 = new s10(kh3Var, 2);
            urd.B(new o53(3, null, 0), kh3Var);
            return s10Var6;
        }
        if (kjd.p(i2, 2048)) {
            return new dc(viewGroup.getContext(), 2);
        }
        if (kjd.p(i2, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY)) {
            ycd ycdVar = new ycd(viewGroup.getContext());
            ycdVar.setShimmerBackground(xcd.a);
            return new s10(ycdVar, 9);
        }
        throw new IllegalStateException(("unknown item view type " + i + "}").toString());
    }
}
