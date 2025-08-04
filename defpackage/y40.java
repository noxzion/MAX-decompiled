package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.concurrent.CancellationException;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class y40 extends ao8 {
    public final /* synthetic */ int X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y40(Context context, ViewGroup viewGroup, int i) {
        super(context, viewGroup);
        this.X0 = i;
    }

    @Override // defpackage.ao8, defpackage.chd
    public void D() {
        switch (this.X0) {
            case 0:
                r40 r40Var = (r40) this.M0;
                r40Var.removeOnAttachStateChangeListener(r40Var.Y0);
                g37 g37Var = r40Var.X0;
                if (g37Var != null) {
                    g37Var.cancel(null);
                }
                r40Var.X0 = null;
                g37 g37Var2 = r40Var.W0;
                if (g37Var2 != null) {
                    g37Var2.cancel(null);
                }
                r40Var.W0 = null;
                break;
            case 4:
                qe5 qe5Var = (qe5) this.M0;
                qe5Var.removeOnAttachStateChangeListener(qe5Var.I0);
                g37 g37Var3 = qe5Var.J0;
                if (g37Var3 != null) {
                    g37Var3.cancel(null);
                }
                qe5Var.J0 = null;
                break;
            case 9:
                bjd bjdVar = (bjd) this.M0;
                bjdVar.removeOnAttachStateChangeListener(bjdVar.Q0);
                g37 g37Var4 = bjdVar.R0;
                if (g37Var4 != null) {
                    g37Var4.cancel(null);
                }
                bjdVar.R0 = null;
                break;
            case 10:
                a6f a6fVar = (a6f) this.M0;
                a6fVar.removeOnAttachStateChangeListener(a6fVar.J0);
                qod qodVar = a6fVar.K0;
                if (qodVar != null) {
                    qodVar.cancel((CancellationException) null);
                }
                a6fVar.K0 = null;
                qod qodVar2 = a6fVar.L0;
                if (qodVar2 != null) {
                    qodVar2.cancel((CancellationException) null);
                }
                a6fVar.L0 = null;
                break;
        }
    }

    @Override // defpackage.ao8
    public void M(MessageModel messageModel) {
        q40 q40Var;
        q40 q40Var2;
        switch (this.X0) {
            case 0:
                rz rzVar = messageModel.y0.d;
                m40 m40Var = rzVar instanceof m40 ? (m40) rzVar : null;
                if (m40Var != null) {
                    ((r40) this.M0).setAudio(m40Var);
                    break;
                }
                break;
            case 2:
                rz rzVar2 = messageModel.y0.d;
                pz0 pz0Var = rzVar2 instanceof pz0 ? (pz0) rzVar2 : null;
                if (pz0Var != null) {
                    ((sb1) this.M0).c(pz0Var);
                    break;
                }
                break;
            case 3:
                rz rzVar3 = messageModel.y0.d;
                ag3 ag3Var = rzVar3 instanceof ag3 ? (ag3) rzVar3 : null;
                if (ag3Var != null) {
                    ((hm3) this.M0).i(ag3Var);
                    break;
                }
                break;
            case 4:
                rz rzVar4 = messageModel.y0.d;
                pc5 pc5Var = rzVar4 instanceof pc5 ? (pc5) rzVar4 : null;
                if (pc5Var != null) {
                    ((qe5) this.M0).setFileInfo(pc5Var);
                    break;
                }
                break;
            case 5:
                rz rzVar5 = messageModel.y0.d;
                b76 b76Var = rzVar5 instanceof b76 ? (b76) rzVar5 : null;
                if (b76Var != null) {
                    ((c76) this.M0).b(b76Var, ir0.b(messageModel.L0 & 2080374784));
                    break;
                }
                break;
            case 6:
                rz rzVar6 = messageModel.y0.d;
                rad radVar = rzVar6 instanceof rad ? (rad) rzVar6 : null;
                if (radVar != null) {
                    ubd ubdVar = (ubd) this.M0;
                    boolean zB = ir0.b(messageModel.L0 & 2080374784);
                    ubdVar.getClass();
                    ubdVar.x0 = km4.y0.r(ubdVar).a().a(zB);
                    t97 t97Var = ubdVar.G0;
                    String str = radVar.c;
                    if (str != null) {
                        View view = (View) t97Var.getValue();
                        ((AppCompatTextView) view).setText(str);
                        view.setVisibility(0);
                    } else if (t97Var.a()) {
                        ((View) t97Var.getValue()).setVisibility(8);
                    }
                    t97 t97Var2 = ubdVar.H0;
                    String str2 = radVar.d;
                    if (str2 != null) {
                        View view2 = (View) t97Var2.getValue();
                        ((AppCompatTextView) view2).setText(str2);
                        view2.setVisibility(0);
                    } else if (t97Var2.a()) {
                        ((View) t97Var2.getValue()).setVisibility(8);
                    }
                    t97 t97Var3 = ubdVar.I0;
                    String str3 = radVar.e;
                    if (str3 != null) {
                        View view3 = (View) t97Var3.getValue();
                        ((AppCompatTextView) view3).setText(str3);
                        view3.setVisibility(0);
                    } else if (t97Var3.a()) {
                        ((View) t97Var3.getValue()).setVisibility(8);
                    }
                    t97 t97Var4 = ubdVar.J0;
                    tp6 tp6Var = radVar.f;
                    if (tp6Var != null) {
                        View view4 = (View) t97Var4.getValue();
                        ((xp6) view4).setImageAttach(tp6Var);
                        view4.setVisibility(0);
                    } else if (t97Var4.a()) {
                        ((View) t97Var4.getValue()).setVisibility(8);
                    }
                    GestureDetector gestureDetector = new GestureDetector(ubdVar.getContext(), new g33(ubdVar, 5, new nya(ubdVar, 19, radVar)));
                    gestureDetector.setIsLongpressEnabled(true);
                    ubdVar.setOnTouchListener(new cg3(gestureDetector, 9));
                    break;
                }
                break;
            case 7:
                rz rzVar7 = messageModel.y0.d;
                gtd gtdVar = rzVar7 instanceof gtd ? (gtd) rzVar7 : null;
                if (gtdVar != null) {
                    KeyEvent.Callback callback = this.M0;
                    etd etdVar = callback instanceof etd ? (etd) callback : null;
                    if (etdVar != null) {
                        etdVar.a(gtdVar.a);
                        break;
                    }
                }
                break;
            case 9:
                rz rzVar8 = messageModel.y0.d;
                wid widVar = rzVar8 instanceof wid ? (wid) rzVar8 : null;
                if (widVar != null) {
                    bjd bjdVar = (bjd) this.M0;
                    bjdVar.setModel(widVar);
                    bjdVar.Q0 = new q40(bjdVar, 9, widVar);
                    if (bjdVar.isAttachedToWindow() && (q40Var = bjdVar.Q0) != null) {
                        q40Var.onViewAttachedToWindow(bjdVar);
                    }
                    bjdVar.addOnAttachStateChangeListener(bjdVar.Q0);
                    break;
                }
                break;
            case 10:
                rz rzVar9 = messageModel.y0.d;
                h5f h5fVar = rzVar9 instanceof h5f ? (h5f) rzVar9 : null;
                if (h5fVar != null) {
                    ((a6f) this.M0).n(h5fVar);
                    break;
                }
                break;
            case 11:
                rz rzVar10 = messageModel.y0.d;
                wid widVar2 = rzVar10 instanceof wid ? (wid) rzVar10 : null;
                if (widVar2 != null) {
                    zid zidVar = (zid) this.M0;
                    zidVar.setModel(widVar2);
                    zidVar.I0 = new q40(zidVar, 8, widVar2);
                    if (zidVar.isAttachedToWindow() && (q40Var2 = zidVar.I0) != null) {
                        q40Var2.onViewAttachedToWindow(zidVar);
                    }
                    zidVar.addOnAttachStateChangeListener(zidVar.I0);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ao8
    public void N(dr0 dr0Var) {
        switch (this.X0) {
            case 0:
                ((r40) this.M0).b();
                break;
            case 1:
                View view = this.M0;
                xk0 xk0Var = view instanceof xk0 ? (xk0) view : null;
                if (xk0Var != null && !xk0Var.w0.b()) {
                    xk0Var.setDateTextColor(dr0Var.b.f);
                    break;
                }
                break;
            case 2:
                ((sb1) this.M0).b();
                break;
            case 3:
                ((hm3) this.M0).e();
                break;
            case 4:
                ((qe5) this.M0).w(dr0Var);
                break;
            case 5:
                ((c76) this.M0).d(dr0Var);
                break;
            case 6:
                ((ubd) this.M0).n(dr0Var);
                break;
            case 7:
                View view2 = this.M0;
                itd itdVar = view2 instanceof itd ? (itd) view2 : null;
                if (itdVar != null && !itdVar.x0.b()) {
                    itdVar.setDateTextColor(dr0Var.b.f);
                    break;
                }
                break;
            case 8:
                KeyEvent.Callback callback = this.M0;
                i04 i04Var = callback instanceof i04 ? (i04) callback : null;
                if (i04Var != null) {
                    i04Var.setDateTextColor(dr0Var.b.f);
                    break;
                }
                break;
            case 9:
                ((bjd) this.M0).w(dr0Var);
                break;
        }
    }

    @Override // defpackage.ao8
    public void P(j53 j53Var) {
        switch (this.X0) {
            case 1:
                View view = this.M0;
                xk0 xk0Var = view instanceof xk0 ? (xk0) view : null;
                if (xk0Var != null && xk0Var.w0.b()) {
                    xk0Var.setDateTextColor(j53Var.b.a);
                    break;
                }
                break;
            case 7:
                View view2 = this.M0;
                itd itdVar = view2 instanceof itd ? (itd) view2 : null;
                if (itdVar != null && itdVar.x0.b()) {
                    itdVar.setDateTextColor(j53Var.b.a);
                    break;
                }
                break;
            case 9:
                bjd bjdVar = (bjd) this.M0;
                bjdVar.H0.onThemeChanged(km4.y0.n(bjdVar.getContext()).g());
                if (!bjdVar.v()) {
                    bjdVar.getDate$message_list_release().setTextColor$message_list_release(j53Var.b.a);
                    break;
                }
                break;
            case 10:
                a6f a6fVar = (a6f) this.M0;
                a6fVar.setDateTextColor(j53Var.b.a);
                Drawable foreground = a6fVar.w0.getForeground();
                w5f w5fVar = foreground instanceof w5f ? (w5f) foreground : null;
                b43 b43Var = j53Var.a;
                k53 k53Var = j53Var.c;
                if (w5fVar != null) {
                    k53Var.getClass();
                    b43Var.getClass();
                    w5fVar.a();
                }
                View viewR = a6fVar.o.R();
                Object foreground2 = viewR != null ? viewR.getForeground() : null;
                w5f w5fVar2 = foreground2 instanceof w5f ? (w5f) foreground2 : null;
                if (w5fVar2 != null) {
                    k53Var.getClass();
                    b43Var.getClass();
                    w5fVar2.a();
                    break;
                }
                break;
            case 11:
                zid zidVar = (zid) this.M0;
                zidVar.setDateTextColor(j53Var.b.a);
                zidVar.B0.onThemeChanged(km4.y0.n(zidVar.getContext()).g());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y40(Context context) {
        super(context, new vfe(context));
        this.X0 = 8;
    }
}
