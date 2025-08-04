package ru.ok.onechat.reactions;

import android.graphics.drawable.Drawable;
import android.text.Spanned;
import defpackage.a1e;
import defpackage.am7;
import defpackage.aw2;
import defpackage.b0c;
import defpackage.bv2;
import defpackage.c0c;
import defpackage.ck5;
import defpackage.cs;
import defpackage.d0c;
import defpackage.dbc;
import defpackage.e0c;
import defpackage.eq4;
import defpackage.ez3;
import defpackage.fn6;
import defpackage.gj;
import defpackage.grd;
import defpackage.h0e;
import defpackage.hcd;
import defpackage.hrd;
import defpackage.hzb;
import defpackage.i05;
import defpackage.i22;
import defpackage.icd;
import defpackage.ik5;
import defpackage.k61;
import defpackage.k6b;
import defpackage.l89;
import defpackage.mt0;
import defpackage.n1g;
import defpackage.n64;
import defpackage.nya;
import defpackage.o23;
import defpackage.ozb;
import defpackage.ph;
import defpackage.r7e;
import defpackage.ryb;
import defpackage.s0c;
import defpackage.sj9;
import defpackage.sk9;
import defpackage.t97;
import defpackage.tkc;
import defpackage.tn7;
import defpackage.tt0;
import defpackage.u09;
import defpackage.uaf;
import defpackage.udd;
import defpackage.v92;
import defpackage.vqc;
import defpackage.vzc;
import defpackage.xs7;
import defpackage.xzc;
import defpackage.yld;
import defpackage.yzb;
import defpackage.zp4;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import ru.ok.onechat.reactions.ReactionsViewModel;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lru/ok/onechat/reactions/ReactionsViewModel;", "Luaf;", "Lv92;", "event", "Ljue;", "onEvent", "(Lv92;)V", "Lsj9;", "onNewReactionEvent", "(Lsj9;)V", "Ll89;", "onMessageDeleteEvent", "(Ll89;)V", "d0c", "reactions_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class ReactionsViewModel extends uaf {
    public final long b;
    public final bv2 c;
    public final xzc d;
    public final tt0 e;
    public final hzb f;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final r7e o;
    public final r7e q;
    public final dbc r;
    public final HashSet s;
    public final r7e t;
    public final hcd u;
    public final s0c v;
    public final grd w;
    public final tkc g = null;
    public final int x = 1;
    public final r7e n = new r7e(new yzb(this, 0));
    public final r7e p = new r7e(new yzb(this, 1));

    public ReactionsViewModel(long j, bv2 bv2Var, xzc xzcVar, tt0 tt0Var, hzb hzbVar, r7e r7eVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8) {
        this.b = j;
        this.c = bv2Var;
        this.d = xzcVar;
        this.e = tt0Var;
        this.f = hzbVar;
        this.h = t97Var3;
        this.i = t97Var4;
        this.j = t97Var5;
        this.k = t97Var;
        this.l = t97Var7;
        this.m = t97Var8;
        this.o = new r7e(new nya(t97Var6, 8, this));
        new HashMap();
        this.q = new r7e(new yzb(this, 2));
        this.r = new dbc(new k6b(17));
        this.s = new HashSet();
        this.t = new r7e(new k61(this, r7eVar, t97Var2, 7));
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 4);
        this.u = hcdVarB;
        this.v = new s0c(hcdVarB);
        grd grdVarA = hrd.a(null);
        this.w = grdVarA;
        xs7.E(am7.r(this), ((n64) t97Var.getValue()).a, null, new b0c(this, null), 2);
        tt0Var.d(this);
        ik5 ik5Var = new ik5(grdVarA, 2);
        int i = zp4.o;
        ez3.N(ez3.J(new ck5(new u09(n1g.Z(ik5Var, mt0.Q(300L, eq4.MILLISECONDS)), 22), new c0c(this, null), 5), ((n64) t97Var.getValue()).a), am7.r(this));
        final WeakReference weakReference = new WeakReference(this);
        ((vqc) xzcVar).m.add(new vzc() { // from class: zzb
            @Override // defpackage.vzc
            public final void a() {
                dbc dbcVar;
                ReactionsViewModel reactionsViewModel = (ReactionsViewModel) weakReference.get();
                if (reactionsViewModel == null || (dbcVar = reactionsViewModel.r) == null) {
                    return;
                }
                dbcVar.b();
            }
        });
        hrd.a(Boolean.FALSE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x027c, code lost:
    
        if (r0.a(r1, r3) != r2) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(ru.ok.onechat.reactions.ReactionsViewModel r27, defpackage.d0c r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.onechat.reactions.ReactionsViewModel.e(ru.ok.onechat.reactions.ReactionsViewModel, d0c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Drawable g(ryb rybVar) {
        yld yldVar;
        Spanned spanned;
        CharSequence charSequence = rybVar.a;
        int length = charSequence.length();
        try {
            spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        } catch (Throwable unused) {
        }
        Object[] spans = spanned != null ? spanned.getSpans(0, length, yld.class) : null;
        yld[] yldVarArr = (yld[]) spans;
        if (yldVarArr == null || (yldVar = (yld) cs.Y(yldVarArr)) == null) {
            return null;
        }
        return yldVar.b();
    }

    @Override // defpackage.uaf
    public final void d() {
        udd.q("ru.ok.onechat.reactions.ReactionsViewModel", "onCleared");
        try {
            this.e.f(this);
        } catch (Throwable unused) {
        }
        f();
    }

    public final void f() {
        udd.q("ru.ok.onechat.reactions.ReactionsViewModel", "cancelChatSubscribeNotifObserving");
        xs7.E(am7.r(this), sk9.a.plus(((n64) this.k.getValue()).a), null, new e0c(this, null), 2);
    }

    public final boolean h() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final i22 i() {
        return (i22) ((aw2) this.c).m(this.b).a.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.lg7 j(defpackage.yr8 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.onechat.reactions.ReactionsViewModel.j(yr8, boolean):lg7");
    }

    public final boolean k() {
        i22 i22VarI;
        if (h() && (i22VarI = i()) != null) {
            return ((!i22VarI.A() && !i22VarI.O()) || i22VarI.D() || i22VarI.N()) ? false : true;
        }
        return false;
    }

    public final void l(d0c d0cVar) {
        if (h() && k()) {
            ryb rybVar = d0cVar.a;
            if (h0e.c0(rybVar)) {
                udd.T("ru.ok.onechat.reactions.ReactionsViewModel", "updateSelfReaction: reaction is blank!", new Object[0]);
            } else {
                if (this.s.contains(Long.valueOf(d0cVar.c))) {
                    return;
                }
                udd.p("ru.ok.onechat.reactions.ReactionsViewModel", "updateSelfReaction: %s for %d", rybVar, Long.valueOf(d0cVar.b));
                this.w.m(null, new i05(d0cVar));
            }
        }
    }

    @a1e
    public final void onEvent(v92 event) {
        long j = this.b;
        Long lValueOf = Long.valueOf(j);
        Long l = event.c;
        udd.p("ru.ok.onechat.reactions.ReactionsViewModel", "onEvent: ChatLastReactionUpdatedEvent: chat.id = %d, event.lastReactedMessageId = %d", lValueOf, l);
        if (j != event.b || l == null) {
            return;
        }
        long jLongValue = l.longValue();
        tkc tkcVar = this.g;
        if (tkcVar != null) {
            tkcVar.b(Long.valueOf(jLongValue), "lastReactedMessageId");
        }
    }

    @a1e
    public final void onMessageDeleteEvent(l89 event) {
        if (event.b != this.b) {
            return;
        }
        this.s.addAll(event.X);
    }

    @a1e
    public final void onNewReactionEvent(sj9 event) {
        ph phVarG;
        String str;
        if (this.b == event.b) {
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "ru.ok.onechat.reactions.ReactionsViewModel", "onNewReactionEvent=" + event, null);
            }
            ryb rybVar = (ryb) o23.W(event.Y);
            if (rybVar == null || (phVarG = ((gj) this.m.getValue()).g(rybVar.a.toString())) == null || (str = phVarG.d) == null) {
                return;
            }
            this.u.g(new ozb(rybVar, event.o, event.X, str, !event.c));
        }
    }
}
