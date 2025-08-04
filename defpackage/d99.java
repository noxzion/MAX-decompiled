package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Tasks;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class d99 extends ol implements qce, tna {
    public final long X;
    public final long Y;
    public final long Z;
    public final long o;
    public final boolean w0;
    public final long x0;

    public d99(long j, long j2, long j3, long j4, long j5, boolean z, long j6) {
        super(j);
        this.Y = j4;
        this.Z = j5;
        this.o = j3;
        this.X = j2;
        this.w0 = z;
        this.x0 = j6;
    }

    public static xga v(vo8 vo8Var) {
        int i;
        zga zgaVar = null;
        zy zyVarF = !vo8Var.o() ? fu7.f(vo8Var.D0) : null;
        if (vo8Var.G0 != null) {
            int i2 = 2;
            int i3 = vo8Var.E0;
            if (i3 == 1) {
                i = i2;
                zgaVar = new zga(i, vo8Var.N0, vo8Var.O0);
            } else if (i3 != 2) {
                i = 1;
                zgaVar = new zga(i, vo8Var.N0, vo8Var.O0);
            } else {
                i2 = 3;
                i = i2;
                zgaVar = new zga(i, vo8Var.N0, vo8Var.O0);
            }
        }
        ArrayList arrayListV = fu7.v(vo8Var.V0);
        wga wgaVar = new wga();
        wgaVar.a = vo8Var.Z;
        wgaVar.b = vo8Var.w0;
        wgaVar.c = zyVarF;
        wgaVar.d = zgaVar;
        wgaVar.e = vo8Var.K0;
        wgaVar.f = vo8Var.Q0;
        wgaVar.h = arrayListV;
        wgaVar.i = vo8Var.X0;
        return wgaVar.a();
    }

    public static d99 x(byte[] bArr) throws ProtoException {
        try {
            Tasks.MsgSend msgSend = (Tasks.MsgSend) gr8.mergeFrom(new Tasks.MsgSend(), bArr);
            return new d99(msgSend.requestId, msgSend.messageId, msgSend.chatId, msgSend.chatServerId, msgSend.userId, msgSend.notify, msgSend.lastKnownDraftTime);
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }

    public final void A(long j, long j2) {
        if (j != 0) {
            ((eha) this.c.y.getValue()).getClass();
            eha.b(j, j2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        ls8 ls8Var;
        g99 g99Var = (g99) lbeVar;
        udd.q("MsgSendApiTask", "onSuccess");
        vo8 vo8VarQ = this.c.d().q(this.X);
        ym8 ym8Var = g99Var.o;
        if (ym8Var != null && vo8VarQ != null && ym8Var.H0 == null && vo8VarQ.n()) {
            udd.S("MsgSendApiTask", "look's like delayed attrs is not supported!", new IllegalStateException("receive message without delayed attrs but send as delayed"));
            to8 to8VarD = this.c.d();
            long j = vo8VarQ.b;
            to8VarD.getClass();
            udd.p("to8", "clearDelayedAttrs %d", Long.valueOf(j));
            ((hz3) to8VarD.a).c.q(j, null, null);
            to8VarD.f.c.remove(Long.valueOf(j));
            ((i99) this.c.A.getValue()).a(this.o, g99Var.c, g99Var.o);
            this.c.b().c(new wt(4));
            return;
        }
        if (vo8VarQ != null && !vo8VarQ.n()) {
            A(g99Var.c, this.X);
        }
        if (vo8VarQ != null && vo8VarQ.z0 == (ls8Var = ls8.DELETED) && vo8VarQ.c == 0) {
            to8 to8VarD2 = this.c.d();
            ym8 ym8Var2 = g99Var.o;
            long j2 = this.o;
            s59 s59Var = bp8.b;
            ((hz3) to8VarD2.a).c.o(ym8Var2, j2, false, ls8Var);
            ((gy9) this.c.a()).C(this.o, this.Y, Collections.singletonList(Long.valueOf(vo8VarQ.b)), Collections.singletonList(Long.valueOf(g99Var.o.a)), null, false, vo8VarQ.n() ? md4.DELAYED : md4.REGULAR);
            udd.q("MsgSendApiTask", "onSuccess: sent api request for deletion locally deleted message");
            return;
        }
        if (vo8VarQ == null || !vo8VarQ.v()) {
            ((i99) this.c.A.getValue()).a(this.o, g99Var.c, g99Var.o);
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.o, "MsgSendApiTask", "onSuccessControlMessage, messageDb.event = " + vo8VarQ.f().a, null);
        }
        if (vo8VarQ.f().a.ordinal() == 1) {
            ArrayList arrayList = vo8VarQ.f().c;
            List list = ((gr3) g99Var.o.w0.get(0)).Y;
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.removeAll(list);
            if (!arrayList2.isEmpty()) {
                this.c.b().c(new a4b(vo8VarQ.x0, arrayList2));
            }
        }
        ((i99) this.c.A.getValue()).a(this.o, g99Var.c, g99Var.o);
        ((gy9) this.c.a()).j(g99Var.c);
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        long j;
        long j2;
        long j3;
        tf3 tf3VarK;
        jj7 jj7Var;
        md4 md4Var;
        long j4;
        long j5;
        udd.o("MsgSendApiTask", "onFail", uaeVar.X);
        to8 to8VarD = this.c.d();
        long j6 = this.X;
        vo8 vo8VarQ = to8VarD.q(j6);
        if (vo8VarQ != null) {
            t52 t52VarC = this.c.c();
            long j7 = this.o;
            i22 i22VarB = t52VarC.B(j7);
            long j8 = i22VarB != null ? i22VarB.b.a : 0L;
            cw8 cw8VarD = ((hz3) this.c.d().a).c.d();
            aec aecVar = cw8VarD.a;
            aecVar.b();
            yv8 yv8Var = cw8VarD.h;
            yz5 yz5VarF = yv8Var.f();
            String str = uaeVar.b;
            yz5VarF.f(1, str);
            yz5VarF.j(2, j6);
            try {
                aecVar.c();
                try {
                    yz5VarF.n();
                    aecVar.r();
                    yv8Var.u(yz5VarF);
                    to8 to8VarD2 = this.c.d();
                    String str2 = uaeVar.o;
                    if (str2 == null) {
                        str2 = "";
                    }
                    cw8 cw8VarD2 = ((hz3) to8VarD2.a).c.d();
                    aecVar = cw8VarD2.a;
                    aecVar.b();
                    th thVar = cw8VarD2.i;
                    yz5 yz5VarF2 = thVar.f();
                    yz5VarF2.f(1, str2);
                    yz5VarF2.j(2, j6);
                    try {
                        aecVar.c();
                        try {
                            yz5VarF2.n();
                            aecVar.r();
                            thVar.u(yz5VarF2);
                            boolean zF = iu7.F(str);
                            long j9 = this.a;
                            long j10 = vo8VarQ.b;
                            if (zF) {
                                j = j7;
                                j2 = j9;
                                j3 = j10;
                                z(vo8VarQ, j8);
                            } else {
                                boolean zV = vo8VarQ.v();
                                md4 md4Var2 = vo8VarQ.Y0;
                                j2 = j9;
                                long j11 = this.Y;
                                if (!zV) {
                                    if ("not.found".equals(str) || "user.not.found".equals(str)) {
                                        j3 = j10;
                                        j = j7;
                                        u(vo8VarQ);
                                        i22 i22VarB2 = this.c.c().B(j);
                                        if (i22VarB2 != null && (tf3VarK = i22VarB2.k()) != null) {
                                            ((di3) this.c.k.getValue()).o(tf3VarK.n());
                                            this.c.b().c(new mw2(Collections.singletonList(Long.valueOf(j)), true));
                                        }
                                        A(j8, j6);
                                    } else if ("privacy.restricted".equals(str)) {
                                        udd.s("MsgSendApiTask", "onFailPrivacyRestricted, message send to dialog, chatId = " + vo8VarQ.x0, null);
                                        u(vo8VarQ);
                                        a4b a4bVar = new a4b(j7, Collections.singletonList(Long.valueOf(this.Z)));
                                        this.c.b().c(a4bVar);
                                        ((gy9) this.c.a()).j(j11);
                                        this.c.b().c(new mw2(Collections.singletonList(Long.valueOf(j7)), true, false, md4.REGULAR, a4bVar, 96));
                                        A(j8, j6);
                                    } else if ("error.phone.binding.required".equals(str)) {
                                        w(vo8VarQ);
                                        A(j8, j6);
                                    } else {
                                        if (("video.not.found".equalsIgnoreCase(str) || "photo.not.found".equalsIgnoreCase(str) || "file.not.found".equalsIgnoreCase(str) || "sticker.not.found".equalsIgnoreCase(str)) && (jj7Var = vo8VarQ.D0) != null && jj7Var.v() > 0 && jj7Var.v() != 0) {
                                            md4Var = md4Var2;
                                            for (int i = 0; i < jj7Var.v(); i++) {
                                                if (!r1g.p(jj7Var.u(i).r)) {
                                                }
                                            }
                                            if (y(vo8VarQ)) {
                                                for (int i2 = 0; i2 < jj7Var.v(); i2++) {
                                                    o10 o10VarU = jj7Var.u(i2);
                                                    this.c.d().v(j10, o10VarU.q, new ss8(6, o10VarU));
                                                }
                                                ((luf) this.c.g.getValue()).a(new u0d(j7, j6));
                                                j4 = j2;
                                                this.c.e().d(j4);
                                                j3 = j10;
                                                j5 = j7;
                                            } else {
                                                j4 = j2;
                                                u(vo8VarQ);
                                                j3 = j10;
                                                j5 = j7;
                                                this.c.b().c(new h99(this.a, uaeVar, this.o));
                                                A(j11, j6);
                                            }
                                            long j12 = j4;
                                            j = j5;
                                            j2 = j12;
                                        } else {
                                            md4Var = md4Var2;
                                        }
                                        j3 = j10;
                                        if ("attachment.not.ready".equals(str)) {
                                            z(vo8VarQ, j8);
                                            ((w10) this.c.B.getValue()).b(vo8VarQ);
                                            j = j7;
                                        } else if ("android.empty.message.and.attach".equals(str)) {
                                            try {
                                                y(vo8VarQ);
                                            } catch (Throwable unused) {
                                            }
                                            A(j8, j6);
                                            j = j7;
                                            ((hz3) this.c.d().a).c.d().o(j, Collections.singletonList(Long.valueOf(j6)), ls8.DELETED);
                                            tt0 tt0VarB = this.c.b();
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(Long.valueOf(j3));
                                            tt0VarB.c(new l89(this.o, arrayList, md4Var));
                                            this.c.e().d(j2);
                                        } else {
                                            j = j7;
                                            u(vo8VarQ);
                                            j2 = j2;
                                            this.c.b().c(new h99(this.a, uaeVar, this.o));
                                            A(j8, j6);
                                        }
                                        j2 = j2;
                                    }
                                } else if ("error.phone.binding.required".equals(str)) {
                                    w(vo8VarQ);
                                } else {
                                    udd.s("MsgSendApiTask", "onFailControlMessage, in event = " + vo8VarQ.f().a, null);
                                    t52 t52VarC2 = this.c.c();
                                    t52VarC2.getClass();
                                    udd.q("t52", "deleteAndUpdateLastMessage, chatId = " + j7);
                                    nj4 nj4Var = t52VarC2.s;
                                    to8 to8Var = (to8) nj4Var.get();
                                    to8Var.getClass();
                                    to8Var.c(j7, Collections.singletonList(Long.valueOf(j10)));
                                    t52VarC2.m.c(new l89(j7, Collections.singletonList(Long.valueOf(j10)), null));
                                    t52VarC2.k0(j7, ((to8) nj4Var.get()).p(j7, md4Var2), true);
                                    ((gy9) this.c.a()).j(j11);
                                    this.c.b().c(new mw2(Collections.singletonList(Long.valueOf(j7)), false));
                                }
                                j3 = j10;
                                j = j7;
                            }
                            this.c.b().c(new ove(j, j3, 0));
                            this.c.b().c(new jh0(j2, uaeVar));
                        } finally {
                        }
                    } catch (Throwable th) {
                        thVar.u(yz5VarF2);
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th2) {
                yv8Var.u(yz5VarF);
                throw th2;
            }
        }
    }

    @Override // defpackage.tna
    public final int e() {
        udd.q("MsgSendApiTask", "onPreExecute");
        vo8 vo8VarQ = this.c.d().q(this.X);
        i22 i22VarB = vo8VarQ != null ? this.c.c().B(vo8VarQ.x0) : this.c.c().B(this.o);
        long j = this.Y;
        if (j == 0 && i22VarB != null) {
            j = i22VarB.b.a;
        }
        ls8 ls8Var = ls8.DELETED;
        if (vo8VarQ != null && vo8VarQ.z0 == ls8Var && vo8VarQ.c == 0) {
            to8 to8VarD = this.c.d();
            long j2 = this.o;
            long j3 = this.X;
            to8VarD.getClass();
            to8VarD.c(j2, Collections.singletonList(Long.valueOf(j3)));
            A(j, this.X);
            return 3;
        }
        if (vo8VarQ == null || vo8VarQ.z0 == ls8Var || vo8VarQ.y0 == bp8.w0) {
            A(j, this.X);
            return 3;
        }
        if (i22VarB == null) {
            ((r4a) ((g15) this.c.u.getValue())).c(new HandledException("chat is null"), true);
            A(j, this.X);
            return 3;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            Locale locale = Locale.ROOT;
            long j4 = i22VarB.a;
            long j5 = vo8VarQ.b;
            StringBuilder sbK = hr1.k(j4, "onPreExecute: chat = ", ", messageId = ");
            sbK.append(j5);
            sbK.append(", serverMessageId = ");
            sbK.append(vo8VarQ.c);
            fn6Var.d(tn7Var, "MsgSendApiTask", sbK.toString(), null);
        }
        if (!i22VarB.J() && i22VarB.b.a == 0 && (!vo8VarQ.v() || vo8VarQ.f().a != s00.b)) {
            return 2;
        }
        if (!((!vo8VarQ.o() && vo8VarQ.m()) ? w10.a(vo8VarQ.D0) : true)) {
            udd.q("MsgSendApiTask", "onPreExecute: attaches not ready, SKIP");
            return 2;
        }
        if (vo8VarQ.x()) {
            g10 g10Var = vo8VarQ.a(j10.B0).n;
            if (g10Var.d() || g10Var.a()) {
                return 2;
            }
        }
        xga xgaVarV = v(vo8VarQ);
        zy zyVar = xgaVarV.c;
        if ((zyVar != null && !zyVar.isEmpty()) || !r1g.p(xgaVarV.b) || xgaVarV.d != null) {
            return 1;
        }
        udd.p("MsgSendApiTask", "createRequest: empty outgoing message chatId = %s, messageId = %s", Long.valueOf(this.o), Long.valueOf(this.X));
        d(new uae("android.empty.message.and.attach", "MsgSend with empty text and attaches", null));
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        vo8 vo8VarQ = this.c.d().q(this.X);
        if (vo8VarQ != null) {
            this.c.d().x(vo8VarQ, bp8.w0);
            this.c.b().c(new ove(vo8VarQ.x0, vo8VarQ.b));
        }
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.MsgSend msgSend = new Tasks.MsgSend();
        msgSend.requestId = this.a;
        msgSend.messageId = this.X;
        msgSend.chatId = this.o;
        long j = this.Y;
        if (j != 0) {
            msgSend.chatServerId = j;
        }
        long j2 = this.Z;
        if (j2 != 0) {
            msgSend.userId = j2;
        }
        msgSend.notify = this.w0;
        msgSend.lastKnownDraftTime = this.x0;
        return gr8.toByteArray(msgSend);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.o;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    @Override // defpackage.ol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ibe i() {
        /*
            r22 = this;
            r0 = r22
            java.lang.String r1 = "MsgSendApiTask"
            java.lang.String r2 = "createRequest"
            defpackage.udd.q(r1, r2)
            pl r2 = r0.c
            to8 r2 = r2.d()
            long r3 = r0.X
            vo8 r2 = r2.q(r3)
            r5 = 0
            if (r2 != 0) goto L22
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r2 = "messageDb is null"
            defpackage.udd.I(r1, r2, r0)
            goto Lac
        L22:
            pl r6 = r0.c
            t52 r6 = r6.c()
            long r7 = r2.x0
            i22 r6 = r6.B(r7)
            long r7 = r0.Y
            r9 = 0
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 != 0) goto L48
            if (r6 == 0) goto L48
            boolean r11 = r6.J()
            if (r11 != 0) goto L48
            o62 r11 = r6.b
            long r11 = r11.a
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 == 0) goto L48
            r14 = r11
            goto L49
        L48:
            r14 = r7
        L49:
            if (r6 == 0) goto L5a
            boolean r6 = r6.G()
            if (r6 == 0) goto L5a
            boolean r6 = r0.w0
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r19 = r6
            goto L5c
        L5a:
            r19 = r5
        L5c:
            xga r2 = v(r2)
            zy r6 = r2.c
            if (r6 == 0) goto L6a
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L9c
        L6a:
            java.lang.String r6 = r2.b
            boolean r6 = defpackage.r1g.p(r6)
            if (r6 == 0) goto L9c
            zga r6 = r2.d
            if (r6 == 0) goto L77
            goto L9c
        L77:
            long r6 = r0.o
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "createRequest: empty outgoing message chatId = %s, messageId = %s"
            defpackage.udd.p(r1, r3, r2)
            uae r1 = new uae
            java.lang.String r2 = "android.empty.message.and.attach"
            java.lang.String r3 = "MsgSend with empty text and attaches"
            r1.<init>(r2, r3, r5)
            r0.d(r1)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
        L9c:
            pn2 r5 = new pn2
            long r3 = r0.Z
            long r0 = r0.x0
            r13 = r5
            r16 = r3
            r18 = r2
            r20 = r0
            r13.<init>(r14, r16, r18, r19, r20)
        Lac:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d99.i():ibe");
    }

    public final void u(vo8 vo8Var) {
        this.c.d().x(vo8Var, bp8.w0);
        this.c.c().k0(this.o, vo8Var, false);
        this.c.e().d(this.a);
    }

    public final void w(vo8 vo8Var) {
        udd.s("MsgSendApiTask", "onFailPhoneBindingRequired, message send to dialog, chatId = " + vo8Var.x0, null);
        u(vo8Var);
        this.c.b().c(new foa(foa.c));
        ((gy9) this.c.a()).j(this.Y);
        this.c.b().c(new mw2(Collections.singletonList(Long.valueOf(this.o)), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067 A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #0 {all -> 0x0065, blocks: (B:23:0x0053, B:26:0x0067), top: B:31:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean y(defpackage.vo8 r8) {
        /*
            r7 = this;
            jj7 r8 = r8.D0
            java.lang.Object r8 = r8.a
            java.util.List r8 = (java.util.List) r8
            java.util.Iterator r8 = r8.iterator()
            r0 = 0
        Lb:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L82
            java.lang.Object r1 = r8.next()
            o10 r1 = (defpackage.o10) r1
            j10 r2 = r1.a
            int r2 = r2.ordinal()
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L42
            r3 = 3
            if (r2 == r3) goto L3b
            r3 = 5
            r6 = 0
            if (r2 == r3) goto L36
            r3 = 9
            if (r2 == r3) goto L2f
        L2d:
            r2 = r4
            goto L47
        L2f:
            v00 r1 = r1.j
            long r2 = r1.a
            java.lang.String r6 = r1.e
            goto L47
        L36:
            i10 r1 = r1.f
            long r2 = r1.a
            goto L47
        L3b:
            n10 r1 = r1.d
            long r2 = r1.a
            java.lang.String r6 = r1.m
            goto L47
        L42:
            a10 r1 = r1.b
            java.lang.String r6 = r1.Z
            goto L2d
        L47:
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 != 0) goto L51
            boolean r4 = defpackage.r1g.p(r6)
            if (r4 != 0) goto Lb
        L51:
            if (r1 == 0) goto L67
            pl r0 = r7.c     // Catch: java.lang.Throwable -> L65
            t97 r0 = r0.z     // Catch: java.lang.Throwable -> L65
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L65
            zxe r0 = (defpackage.zxe) r0     // Catch: java.lang.Throwable -> L65
            v63 r0 = r0.b(r2)     // Catch: java.lang.Throwable -> L65
            r0.a()     // Catch: java.lang.Throwable -> L65
            goto L80
        L65:
            r0 = move-exception
            goto L79
        L67:
            pl r0 = r7.c     // Catch: java.lang.Throwable -> L65
            t97 r0 = r0.z     // Catch: java.lang.Throwable -> L65
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L65
            zxe r0 = (defpackage.zxe) r0     // Catch: java.lang.Throwable -> L65
            v63 r0 = r0.e(r6)     // Catch: java.lang.Throwable -> L65
            r0.a()     // Catch: java.lang.Throwable -> L65
            goto L80
        L79:
            java.lang.String r1 = "MsgSendApiTask"
            java.lang.String r2 = "onAttachNotFound: failed"
            defpackage.udd.s(r1, r2, r0)
        L80:
            r0 = 1
            goto Lb
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d99.y(vo8):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(defpackage.vo8 r8, long r9) {
        /*
            r7 = this;
            pl r0 = r7.c
            to8 r0 = r0.d()
            bp8 r1 = defpackage.bp8.X
            r0.x(r8, r1)
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 == 0) goto L7a
            pl r7 = r7.c
            t97 r7 = r7.y
            java.lang.Object r7 = r7.getValue()
            r1 = r7
            eha r1 = (defpackage.eha) r1
            r1.getClass()
            if (r0 != 0) goto L22
            goto L7a
        L22:
            boolean r7 = r8.y()
            if (r7 == 0) goto L2c
            e00 r7 = defpackage.e00.PHOTO
        L2a:
            r4 = r7
            goto L74
        L2c:
            boolean r7 = r8.s()
            if (r7 == 0) goto L35
            e00 r7 = defpackage.e00.AUDIO
            goto L2a
        L35:
            j10 r7 = defpackage.j10.o
            boolean r0 = r8.l(r7)
            if (r0 == 0) goto L40
            e00 r7 = defpackage.e00.VIDEO
            goto L2a
        L40:
            boolean r0 = r8.l(r7)
            r2 = 0
            if (r0 == 0) goto L5f
            boolean r0 = r8.C()
            if (r0 == 0) goto L56
            jj7 r0 = r8.D0
            o10 r7 = r0.x(r7)
            n10 r7 = r7.d
            goto L57
        L56:
            r7 = r2
        L57:
            int r7 = r7.b
            r0 = 2
            if (r7 != r0) goto L5f
            e00 r7 = defpackage.e00.VIDEO_MSG
            goto L2a
        L5f:
            j10 r7 = defpackage.j10.y0
            boolean r7 = r8.l(r7)
            if (r7 == 0) goto L6a
            e00 r7 = defpackage.e00.FILE
            goto L2a
        L6a:
            boolean r7 = r8.B()
            if (r7 == 0) goto L73
            e00 r7 = defpackage.e00.STICKER
            goto L2a
        L73:
            r4 = r2
        L74:
            long r5 = r8.b
            r2 = r9
            r1.f(r2, r4, r5)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d99.z(vo8, long):void");
    }
}
