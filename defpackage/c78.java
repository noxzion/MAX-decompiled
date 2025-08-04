package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes.dex */
public final class c78 extends r6c {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public final Object g;

    public c78(Context context, vz0 vz0Var, e78 e78Var) {
        this.a = 0;
        this.f = vz0Var;
        this.g = e78Var;
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.c = 50;
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        View viewR;
        MessageModel messageModelK;
        View viewR2;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                int i4 = this.c;
                if (i2 > 0) {
                    int i5 = this.e + i2;
                    this.e = i5;
                    if (i5 >= i4 || i2 >= i3) {
                        ((s16) this.g).invoke();
                        this.e = 0;
                        this.d = 0;
                        return;
                    }
                    return;
                }
                if (i2 < 0) {
                    int i6 = this.d + i2;
                    this.d = i6;
                    if (Math.abs(i6) >= i4 || Math.abs(i2) >= i3) {
                        ((s16) this.f).invoke();
                        this.d = 0;
                        this.e = 0;
                        return;
                    }
                    return;
                }
                return;
            default:
                LinearLayoutManager linearLayoutManagerQ = gp0.q(recyclerView);
                if (linearLayoutManagerQ == null) {
                    throw new IllegalStateException("Only linear layout manger supported");
                }
                this.b = linearLayoutManagerQ.W0();
                int iY0 = linearLayoutManagerQ.Y0();
                this.d = iY0;
                int i7 = this.b;
                if (i7 == -1 || iY0 == -1) {
                    return;
                }
                int i8 = this.c;
                Rect rect = (Rect) this.f;
                if (i7 < i8 && (viewR2 = linearLayoutManagerQ.r(i7)) != null) {
                    viewR2.getLocalVisibleRect(rect);
                    if (rect.height() >= viewR2.getMeasuredHeight() * 0.3f) {
                        this.c = this.b;
                    }
                }
                int i9 = this.d;
                if (i9 <= this.e || (viewR = linearLayoutManagerQ.r(i9)) == null) {
                    return;
                }
                if (!viewR.getLocalVisibleRect(rect) || rect.height() < viewR.getMeasuredHeight() * 0.3f) {
                    this.d = linearLayoutManagerQ.X0();
                }
                int i10 = this.d;
                boolean zH = false;
                if (i10 >= 0) {
                    MessagesListWidget messagesListWidget = (MessagesListWidget) this.g;
                    if (i10 < messagesListWidget.E0.j() && (messageModelK = messagesListWidget.E0.K(i10)) != null) {
                        zH = messagesListWidget.t0().H(messageModelK);
                    }
                }
                if (zH) {
                    this.e = this.d;
                    return;
                }
                return;
        }
    }

    public c78(MessagesListWidget messagesListWidget) {
        this.a = 1;
        this.g = messagesListWidget;
        this.f = new Rect();
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = -1;
    }
}
