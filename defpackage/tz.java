package defpackage;

import android.graphics.Point;
import android.text.Editable;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.video.VideoViewerWidget;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.zoom.ZoomableDraweeView;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.contacts.profile.FrgContactAvatar;
import ru.ok.messages.media.attaches.AttachPhotoView;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;
import ru.ok.messages.media.mediabar.LocalPhotoView;
import ru.ok.messages.views.fragments.FrgProfilePhoto;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class tz extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tz(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        WeakReference weakReference;
        KeyEvent.Callback callback;
        switch (this.a) {
            case 4:
                sm1 sm1Var = (sm1) this.b;
                pm1 pm1Var = sm1Var.f1;
                if (pm1Var != null) {
                    pm1Var.y(sm1Var.l1);
                }
                return sm1Var.f1 != null;
            case 5:
                afc afcVar = ((yz2) this.b).d;
                if (afcVar == null || (weakReference = (WeakReference) afcVar.a) == null || (callback = (View) weakReference.get()) == null) {
                    return false;
                }
                GestureDetector.OnDoubleTapListener onDoubleTapListener = callback instanceof GestureDetector.OnDoubleTapListener ? (GestureDetector.OnDoubleTapListener) callback : null;
                if (onDoubleTapListener != null) {
                    return onDoubleTapListener.onDoubleTap(motionEvent);
                }
                return false;
            case 6:
                jn jnVar = (jn) this.b;
                int i = jnVar.b;
                if (i == 0) {
                    int i2 = i + 1;
                    jnVar.b = i2;
                    sj4 sj4Var = (sj4) jnVar.c;
                    if (sj4Var != null) {
                        sj4Var.c(i2);
                    }
                }
                return true;
            case 8:
                yj4 yj4Var = (yj4) this.b;
                int i3 = yj4Var.c;
                if (i3 == 0) {
                    int i4 = i3 + 1;
                    yj4Var.c = i4;
                    xj4 xj4Var = yj4Var.a;
                    if (xj4Var != null) {
                        xj4Var.c(i4);
                    }
                }
                return true;
            case 11:
                j76 j76Var = (j76) this.b;
                float currentScale = j76Var.getCurrentScale() * ((float) Math.pow(j76Var.getMaxScale() / j76Var.getMinScale(), 1.0f / j76Var.a1));
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (currentScale > j76Var.getMaxScale()) {
                    currentScale = j76Var.getMaxScale();
                }
                float currentScale2 = j76Var.getCurrentScale();
                nz6 nz6Var = new nz6(j76Var, currentScale2, currentScale - currentScale2, x, y);
                j76Var.O0 = nz6Var;
                j76Var.post(nz6Var);
                return super.onDoubleTap(motionEvent);
            case LangUtils.HASH_SEED /* 17 */:
                float x2 = motionEvent.getX();
                xvf xvfVar = (xvf) this.b;
                xvfVar.i = x2;
                xvfVar.j = motionEvent.getY();
                xvfVar.k = 1;
                return true;
            case 18:
                ((ZoomableDraweeView) this.b).I0.a(motionEvent.getX(), motionEvent.getY());
                return true;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.onDoubleTapEvent(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
            case 6:
            case 7:
            case 8:
            case 11:
            case Protos.Attaches.Attach.PRESENT /* 12 */:
            case Protos.Attaches.Attach.LOCATION /* 14 */:
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
            case LangUtils.HASH_SEED /* 17 */:
            default:
                return super.onDown(motionEvent);
            case 2:
                return true;
            case 3:
                return true;
            case 4:
                return true;
            case 5:
                yz2 yz2Var = (yz2) this.b;
                yz2Var.g = false;
                Spannable spannable = yz2Var.e;
                if (spannable == null) {
                    return false;
                }
                yz2Var.f = yz2.a(yz2Var, yz2Var.d, spannable, motionEvent);
                return yz2Var.f != null;
            case 9:
                return true;
            case 10:
                return true;
            case 13:
                jq8 jq8Var = (jq8) this.b;
                Editable text = jq8Var.c.getText();
                if (text == null) {
                    return false;
                }
                aq8.a.onTouchEvent(jq8Var.c, text, motionEvent);
                return false;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return true;
            case 18:
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        Spannable spannable;
        sf7 sf7Var;
        sf7 sf7Var2;
        String str;
        Object obj = this.b;
        switch (this.a) {
            case 3:
                gm1 gm1Var = (gm1) obj;
                em1 em1Var = gm1Var.j1;
                if (em1Var != null) {
                    le1 le1Var = gm1Var.m1;
                    Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
                    smc smcVar = CallScreen.T0;
                    ((yg1) em1Var).a.z0().x(le1Var, point);
                    break;
                }
                break;
            case 4:
                sm1 sm1Var = (sm1) obj;
                pm1 pm1Var = sm1Var.f1;
                if (pm1Var != null) {
                    pm1Var.v(sm1Var.l1, new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY()));
                    break;
                }
                break;
            case 5:
                yz2 yz2Var = (yz2) obj;
                afc afcVar = yz2Var.d;
                if (afcVar != null && (spannable = yz2Var.e) != null && spannable.length() != 0) {
                    ClickableSpan clickableSpanA = yz2.a(yz2Var, afcVar, spannable, motionEvent);
                    if (clickableSpanA instanceof URLSpan) {
                        sf7Var = sf7.a;
                        yz2Var.c = ((URLSpan) clickableSpanA).getURL();
                    } else if (clickableSpanA instanceof lf7) {
                        sf7Var = sf7.Y;
                        yz2Var.c = ((lf7) clickableSpanA).b;
                    } else if (clickableSpanA instanceof ip8) {
                        fp8 fp8Var = ((ip8) clickableSpanA).a;
                        if (fp8Var.c == ep8.a) {
                            sf7 sf7Var3 = sf7.X;
                            int i = fp8Var.e;
                            try {
                                yz2Var.c = spannable.subSequence(((ip8) clickableSpanA).a.d, ((ip8) clickableSpanA).a.e).toString();
                                sf7Var2 = sf7Var3;
                                yz2Var.f = clickableSpanA;
                                str = yz2Var.c;
                                if (str != null && str.length() != 0) {
                                    yz2Var.a.e(clickableSpanA, spannable.getSpanStart(clickableSpanA), spannable.getSpanEnd(clickableSpanA), str, sf7Var2, motionEvent);
                                    yz2Var.g = true;
                                    break;
                                }
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                    } else if (clickableSpanA instanceof efb) {
                        sf7Var = sf7.X;
                        yz2Var.c = ((efb) clickableSpanA).a;
                    }
                    sf7Var2 = sf7Var;
                    yz2Var.f = clickableSpanA;
                    str = yz2Var.c;
                    if (str != null) {
                        yz2Var.a.e(clickableSpanA, spannable.getSpanStart(clickableSpanA), spannable.getSpanEnd(clickableSpanA), str, sf7Var2, motionEvent);
                        yz2Var.g = true;
                    }
                }
                break;
            default:
                super.onLongPress(motionEvent);
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 11:
                ((j76) this.b).g(-f, -f2);
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        uz uzVar;
        q51 q51Var;
        s16 s16Var;
        WeakReference weakReference;
        sj4 sj4Var;
        xj4 xj4Var;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                AttachPhotoView attachPhotoView = (AttachPhotoView) obj;
                if (!attachPhotoView.N0.e(attachPhotoView.getMeasuredWidth() / 2, attachPhotoView.getMeasuredHeight() / 2, motionEvent) && (uzVar = attachPhotoView.M0) != null) {
                    ((FrgAttachPhoto) uzVar).F1(attachPhotoView.U0);
                }
                return true;
            case 1:
            case 11:
            case 13:
            default:
                return super.onSingleTapConfirmed(motionEvent);
            case 2:
                w51 w51Var = (w51) obj;
                v51 v51Var = w51Var.N0;
                if (v51Var != null && (q51Var = ((r51) ((wwc) v51Var).b).S0) != null) {
                    smc smcVar = CallScreen.T0;
                    CallScreen callScreen = ((pg1) q51Var).a;
                    if (callScreen.z0().q(callScreen.u0().g)) {
                        CallScreen.o0(callScreen);
                    }
                }
                return w51Var.N0 != null;
            case 3:
                gm1 gm1Var = (gm1) obj;
                em1 em1Var = gm1Var.j1;
                if (em1Var != null) {
                    smc smcVar2 = CallScreen.T0;
                    CallScreen callScreen2 = ((yg1) em1Var).a;
                    if (callScreen2.z0().q(callScreen2.u0().g)) {
                        CallScreen.o0(callScreen2);
                    }
                }
                return gm1Var.j1 != null;
            case 4:
                sm1 sm1Var = (sm1) obj;
                pm1 pm1Var = sm1Var.f1;
                if (pm1Var != null) {
                    pm1Var.G(sm1Var.l1);
                }
                return sm1Var.f1 != null;
            case 5:
                yz2 yz2Var = (yz2) obj;
                afc afcVar = yz2Var.d;
                View view = (afcVar == null || (weakReference = (WeakReference) afcVar.a) == null) ? null : (View) weakReference.get();
                ClickableSpan clickableSpan = yz2Var.f;
                if (clickableSpan == null || view == null) {
                    yz2Var.g = false;
                    if (clickableSpan == null && view != null && (s16Var = yz2Var.h) != null) {
                        if (s16Var != null) {
                            s16Var.invoke();
                        }
                        yz2Var.d = null;
                    }
                } else {
                    if (!yz2Var.g) {
                        clickableSpan.onClick(view);
                    }
                    yz2Var.d = null;
                    yz2Var.f = null;
                    yz2Var.e = null;
                    yz2Var.c = null;
                    yz2Var.g = false;
                }
                return true;
            case 6:
                jn jnVar = (jn) obj;
                if (jnVar.b == 0 && (sj4Var = (sj4) jnVar.c) != null) {
                    sj4Var.b();
                }
                return true;
            case 7:
                ygd ygdVar = (ygd) ((vj4) obj).e;
                ygdVar.getClass();
                k77[] k77VarArr = VideoViewerWidget.y0;
                i9f i9fVarN0 = ((VideoViewerWidget) ygdVar.a).n0();
                if (i9fVarN0 != null) {
                    ((ChatMediaViewerScreen) i9fVarN0).E0(true);
                }
                return super.onSingleTapConfirmed(motionEvent);
            case 8:
                yj4 yj4Var = (yj4) obj;
                if (yj4Var.c == 0 && (xj4Var = yj4Var.a) != null) {
                    xj4Var.b();
                }
                return true;
            case 9:
                FrgContactAvatar frgContactAvatar = (FrgContactAvatar) obj;
                if (frgContactAvatar.M1) {
                    frgContactAvatar.M1 = false;
                } else if (frgContactAvatar.s1() != null) {
                    frgContactAvatar.s1().e();
                }
                return true;
            case 10:
                FrgProfilePhoto frgProfilePhoto = (FrgProfilePhoto) obj;
                if (frgProfilePhoto.s1() != null) {
                    frgProfilePhoto.s1().e();
                }
                return true;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int i = LocalPhotoView.M0;
                udd.n("ru.ok.messages.media.mediabar.LocalPhotoView", "onSingleTapConfirmed");
                ql7 ql7Var = ((LocalPhotoView) obj).L0;
                if (ql7Var != null) {
                    ql7Var.b();
                }
                return true;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                se9 se9Var = ((id9) obj).y0;
                if (se9Var != null) {
                    se9Var.o(new ai0(18));
                }
                return super.onSingleTapConfirmed(motionEvent);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                rpa rpaVar = ((spa) obj).M0;
                if (rpaVar != null) {
                    rpaVar.i();
                }
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        xw6 xw6Var;
        Object obj = this.b;
        switch (this.a) {
            case 1:
                ku0 ku0Var = (ku0) obj;
                iu0 iu0Var = ku0Var.D0;
                yt0 yt0Var = ku0Var.E0;
                eu0 eu0Var = ku0Var.F0;
                if (iu0Var != null && yt0Var != null && eu0Var != null && !yt0Var.w0) {
                    yw6 yw6Var = (yw6) iu0Var;
                    n14 n14Var = yw6Var.y0;
                    n14Var.getClass();
                    if (n14Var.b) {
                        n14Var.b = false;
                        vw6 vw6Var = yw6Var.o;
                        if (vw6Var != null && (xw6Var = yw6Var.x0) != null) {
                            long j = yw6Var.c;
                            k77[] k77VarArr = MessagesListWidget.b1;
                            zz8 zz8VarT0 = ((MessagesListWidget) ((ss8) xw6Var).b).t0();
                            zz8VarT0.p1.o1(zz8VarT0, zz8.I1[5], xs7.D(zz8VarT0.a, ((n3a) zz8VarT0.Y).b(), ru3.b, new dy8(yt0Var, zz8VarT0, j, vw6Var, eu0Var, null)));
                        }
                        yw6Var.postDelayed(new re(13, (gz3) n14Var.c), n14Var.a);
                    }
                }
                ku0Var.E0 = null;
                ku0Var.F0 = null;
                ku0Var.invalidate();
                return true;
            case 5:
                yz2 yz2Var = (yz2) obj;
                if (yz2Var.i) {
                    Runnable runnable = yz2Var.j;
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    onSingleTapConfirmed(motionEvent);
                }
                return false;
            case 6:
                jn jnVar = (jn) obj;
                int i = jnVar.b;
                if (i > 0) {
                    int i2 = i + 1;
                    jnVar.b = i2;
                    sj4 sj4Var = (sj4) jnVar.c;
                    if (sj4Var != null) {
                        sj4Var.c(i2);
                    }
                }
                return true;
            case 8:
                yj4 yj4Var = (yj4) obj;
                int i3 = yj4Var.c;
                if (i3 > 0) {
                    int i4 = i3 + 1;
                    yj4Var.c = i4;
                    xj4 xj4Var = yj4Var.a;
                    if (xj4Var != null) {
                        xj4Var.c(i4);
                    }
                }
                return true;
            case 13:
                jq8 jq8Var = (jq8) obj;
                Editable text = jq8Var.c.getText();
                if (text != null) {
                    aq8.a.onTouchEvent(jq8Var.c, text, motionEvent);
                }
                return false;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                n7d n7dVar = (n7d) obj;
                if (!n7dVar.T0.a() || ((eda) n7dVar.T0.getValue()).isEnabled()) {
                    return false;
                }
                k7d k7dVar = n7dVar.W0;
                if (k7dVar != null) {
                    k7dVar.T(n7dVar.getModelItem().getItemId());
                }
                return true;
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
