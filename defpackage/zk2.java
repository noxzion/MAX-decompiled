package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.view.WindowInsets;
import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.sdk.messagewrite.MessageWriteWidget;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes.dex */
public final class zk2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zk2 zk2Var = (zk2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zk2 zk2Var = new zk2(continuation, this.Y);
        zk2Var.X = obj;
        return zk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        View videoMessageRecordAnchor;
        Activity activityD;
        wx3.H(obj);
        g3c g3cVar = (g3c) this.X;
        boolean z = g3cVar instanceof b3c;
        ChatScreen chatScreen = this.Y;
        if (z) {
            k77[] k77VarArr = ChatScreen.n1;
            nn2 nn2VarL0 = chatScreen.L0();
            List listSingletonList = Collections.singletonList(((b3c) g3cVar).a);
            Long lW = chatScreen.B0().w();
            pt8 pt8VarV = chatScreen.B0().v();
            nn2VarL0.B(null, listSingletonList, false, lW, pt8VarV != null ? pt8VarV.a() : null);
            tt6 tt6Var = (tt6) chatScreen.k1.getValue();
            if (tt6Var != null) {
                tt6Var.f(Collections.singleton(new st6(qt6.o, 1)), mnc.CHAT);
            }
        } else if (g3cVar instanceof e3c) {
            ChatScreen.P0(chatScreen, null, String.valueOf(((e3c) g3cVar).a.a(chatScreen.getContext())), null, null, 13);
        } else if (g3cVar instanceof d3c) {
            ul2 ul2Var = ul2.c;
            if (!ul2Var.P1().d() && (activityD = ((y3a) ul2Var.P1().a()).f().C().d()) != null) {
                activityD.finish();
            }
        } else if (g3cVar instanceof f3c) {
            k77[] k77VarArr2 = ChatScreen.n1;
            MessageWriteWidget messageWriteWidgetC0 = chatScreen.C0();
            if (messageWriteWidgetC0 != null) {
                f3c f3cVar = (f3c) g3cVar;
                int[] iArr = new int[2];
                int iOrdinal = f3cVar.a.ordinal();
                if (iOrdinal == 0) {
                    videoMessageRecordAnchor = messageWriteWidgetC0.p0().getVideoMessageRecordAnchor();
                } else {
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    videoMessageRecordAnchor = messageWriteWidgetC0.p0().getAudioRecordAnchor();
                }
                View view = videoMessageRecordAnchor;
                if (view != null) {
                    view.getLocationOnScreen(iArr);
                    int iP = me4.p(18, dh4.c().getDisplayMetrics().density, (jjd.o(messageWriteWidgetC0.getContext()) - iArr[0]) - (view.getWidth() / 2));
                    WindowInsets rootWindowInsets = messageWriteWidgetC0.requireView().getRootWindowInsets();
                    int i = rootWindowInsets != null ? nsf.f(null, rootWindowInsets).a.f(7).d : 0;
                    int i2 = e87.a;
                    Point point = new Point(iP, (messageWriteWidgetC0.p0().getHeight() - a24.X(8 * dh4.c().getDisplayMetrics().density)) + i + (e87.b(e87.c) ? e87.a(messageWriteWidgetC0.getContext()) : 0));
                    jme jmeVar = messageWriteWidgetC0.H0;
                    if (jmeVar == null || !jmeVar.isShowing()) {
                        jme jmeVar2 = messageWriteWidgetC0.H0;
                        if (jmeVar2 != null) {
                            jmeVar2.dismiss();
                        }
                        jme jmeVar3 = new jme(messageWriteWidgetC0.getContext(), view, new ib7(28), (s16) null, 2, 3, 8);
                        jmeVar3.d(f3cVar.b);
                        jmeVar3.e(point, 8388693, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
                        jmeVar3.setOnDismissListener(new su8(messageWriteWidgetC0, 0));
                        messageWriteWidgetC0.H0 = jmeVar3;
                    } else {
                        jme jmeVar4 = messageWriteWidgetC0.H0;
                        if (jmeVar4 != null) {
                            jmeVar4.e(point, 8388693, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
                        }
                    }
                }
            }
        } else {
            if (!(g3cVar instanceof c3c)) {
                throw new NoWhenBranchMatchedException();
            }
            c3c c3cVar = (c3c) g3cVar;
            int iOrdinal2 = c3cVar.a.ordinal();
            boolean z2 = c3cVar.b;
            if (iOrdinal2 == 0) {
                k77[] k77VarArr3 = ChatScreen.n1;
                nn2 nn2VarL02 = chatScreen.L0();
                i22 i22Var = (i22) nn2VarL02.Z0.a.getValue();
                if (i22Var != null) {
                    long j = i22Var.b.a;
                    t97 t97Var = nn2VarL02.K0;
                    if (z2) {
                        eha ehaVar = (eha) t97Var.getValue();
                        ehaVar.getClass();
                        if (j != 0) {
                            ehaVar.f(j, e00.VIDEO_MSG, -2L);
                        }
                    } else {
                        eha ehaVar2 = (eha) t97Var.getValue();
                        if (j == 0) {
                            ehaVar2.getClass();
                        } else {
                            ehaVar2.getClass();
                            eha.b(j, -2L);
                        }
                    }
                }
            } else {
                if (iOrdinal2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                k77[] k77VarArr4 = ChatScreen.n1;
                nn2 nn2VarL03 = chatScreen.L0();
                i22 i22Var2 = (i22) nn2VarL03.Z0.a.getValue();
                if (i22Var2 != null) {
                    long j2 = i22Var2.b.a;
                    t97 t97Var2 = nn2VarL03.K0;
                    if (z2) {
                        eha ehaVar3 = (eha) t97Var2.getValue();
                        ehaVar3.getClass();
                        if (j2 != 0) {
                            ehaVar3.f(j2, e00.AUDIO, -1L);
                        }
                    } else {
                        eha ehaVar4 = (eha) t97Var2.getValue();
                        if (j2 == 0) {
                            ehaVar4.getClass();
                        } else {
                            ehaVar4.getClass();
                            eha.b(j2, -1L);
                        }
                    }
                }
            }
        }
        return jue.a;
    }
}
