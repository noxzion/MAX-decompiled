package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final class c14 extends n14 implements View.OnClickListener {
    public final View.OnClickListener o;

    public /* synthetic */ c14(View.OnClickListener onClickListener, int i) {
        this(300L, onClickListener);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.b) {
            this.b = false;
            this.o.onClick(view);
            view.postDelayed(new re(13, (gz3) this.c), this.a);
        }
    }

    public c14(long j, View.OnClickListener onClickListener) {
        super(j);
        this.o = onClickListener;
    }
}
