package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import ru.ok.tamtam.nano.Tasks;
import ru.ok.tamtam.nano.a;

/* loaded from: classes2.dex */
public final class ja3 extends ol implements qce, tna {
    public final boolean X;
    public final gze Y;
    public final boolean Z;
    public final long o;
    public final long[] w0;
    public final boolean x0;
    public final List y0;
    public final List z0;

    public ja3(long j, long j2, boolean z, gze gzeVar, boolean z2, long[] jArr, boolean z3, ArrayList arrayList, ArrayList arrayList2) {
        super(j);
        this.o = j2;
        this.X = z;
        this.Y = gzeVar;
        this.Z = z2;
        this.w0 = jArr;
        this.x0 = z3;
        this.y0 = arrayList;
        this.z0 = arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:91:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.ja3 v(byte[] r30) throws ru.ok.tamtam.nano.ProtoException {
        /*
            Method dump skipped, instructions count: 766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja3.v(byte[]):ja3");
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        List list;
        if (lbeVar instanceof la3) {
            la3 la3Var = (la3) lbeVar;
            ((j2b) ((g2b) this.c.c.getValue())).b.l("hash", la3Var.c);
            this.c.b().c(new j7e(true));
            if (la3Var.o != null) {
                ((j2b) ((g2b) this.c.c.getValue())).c.w(la3Var.o);
                if (Boolean.FALSE.equals(la3Var.o.u)) {
                    i03 i03Var = (i03) ((f03) this.c.e.getValue());
                    i03Var.l("app.pin_" + i03Var.s(), null);
                }
                this.c.b().c(new wt(2));
            }
            List list2 = this.z0;
            if (list2 == null || (list = this.y0) == null || ((v72) this.c.v.getValue()) == null || !this.x0) {
                return;
            }
            ((b92) ((v72) this.c.v.getValue())).f(list, new HashSet(list2));
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        this.c.b().c(new j7e(false));
        if ("favorite.chats.limit".equals(uaeVar.b)) {
            this.c.c().V(this.o, false);
        }
        String str = uaeVar.b;
        if (r1g.q(str) && (str.equals("wrong.device.token") || str.equals("WRONG_DEVICE_TOKEN"))) {
            ((lqc) ((f03) this.c.e.getValue())).l("user.fcmToken", "");
            ((b9e) ((tf4) ((rf4) this.c.b.getValue())).i.getValue()).d();
        }
        if (uaeVar instanceof lae) {
            return;
        }
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae A[RETURN] */
    @Override // defpackage.tna
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int e() {
        /*
            r7 = this;
            pl r0 = r7.c
            jee r0 = r0.e()
            una r1 = defpackage.una.Z
            long r2 = r7.a
            java.util.List r0 = r0.h(r2, r1)
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            java.lang.String r2 = "ja3"
            r3 = 3
            if (r1 == 0) goto L37
            java.lang.Object r1 = r0.next()
            zde r1 = (defpackage.zde) r1
            tna r4 = r1.f
            ja3 r4 = (defpackage.ja3) r4
            boolean r4 = r7.equals(r4)
            if (r4 == 0) goto L12
            lee r4 = defpackage.lee.X
            lee r1 = r1.b
            if (r1 == r4) goto L12
            java.lang.String r7 = "onPreExecute: removed existent config task"
            defpackage.udd.q(r2, r7)
            return r3
        L37:
            boolean r0 = r7.Z
            r1 = 1
            if (r0 == 0) goto L3d
            return r1
        L3d:
            boolean r0 = r7.X
            if (r0 == 0) goto L5f
            java.lang.String r7 = r7.u()
            boolean r7 = defpackage.r1g.p(r7)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "onPreExecute: tokenEmpty="
            r0.<init>(r4)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            defpackage.udd.q(r2, r0)
            if (r7 == 0) goto L5d
            goto L5e
        L5d:
            r3 = r1
        L5e:
            return r3
        L5f:
            gze r0 = r7.Y
            if (r0 == 0) goto L64
            return r1
        L64:
            long[] r0 = r7.w0
            if (r0 == 0) goto L6c
            int r0 = r0.length
            if (r0 <= 0) goto L6c
            return r1
        L6c:
            boolean r0 = r7.x0
            if (r0 == 0) goto L71
            return r1
        L71:
            pl r0 = r7.c
            t52 r0 = r0.c()
            long r4 = r7.o
            i22 r7 = r0.B(r4)
            if (r7 == 0) goto Laf
            boolean r0 = r7.A()
            if (r0 != 0) goto L86
            goto Laf
        L86:
            o62 r7 = r7.b
            n62 r0 = r7.b
            int r0 = r0.ordinal()
            r2 = 2
            if (r0 == 0) goto La7
            if (r0 == r1) goto L9e
            if (r0 != r2) goto L96
            goto L9e
        L96:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "invalid chat type"
            r7.<init>(r0)
            throw r7
        L9e:
            long r3 = r7.a
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto Lae
            goto Lad
        La7:
            m62 r0 = defpackage.m62.Z
            m62 r7 = r7.c
            if (r7 != r0) goto Lae
        Lad:
            return r2
        Lae:
            return r1
        Laf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja3.e():int");
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        if (this == obj) {
            return true;
        }
        if (obj == null || ja3.class != obj.getClass()) {
            return false;
        }
        ja3 ja3Var = (ja3) obj;
        if (this.o != ja3Var.o || this.X != ja3Var.X || this.Z != ja3Var.Z || this.x0 != ja3Var.x0) {
            return false;
        }
        List list3 = this.z0;
        if (list3 != null && (list2 = ja3Var.z0) != null && !list3.equals(list2)) {
            return false;
        }
        List list4 = this.y0;
        if (list4 != null && (list = ja3Var.y0) != null && !list4.equals(list)) {
            return false;
        }
        gze gzeVar = ja3Var.Y;
        gze gzeVar2 = this.Y;
        return gzeVar2 != null ? gzeVar2.equals(gzeVar) : gzeVar == null;
    }

    @Override // defpackage.tna
    public final void f() {
        this.c.e().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        List list;
        Tasks.Config config = new Tasks.Config();
        config.requestId = this.a;
        config.chatId = this.o;
        config.isPushToken = this.X;
        config.reset = this.Z;
        config.isForFolders = this.x0;
        gze gzeVar = this.Y;
        if (gzeVar == null) {
            config.userSettings = new HashMap();
        } else {
            yr yrVar = new yr(0);
            Boolean bool = gzeVar.a;
            if (bool != null) {
                yrVar.put("pushNewContacts", String.valueOf(bool));
            }
            Long l = gzeVar.b;
            if (l != null) {
                yrVar.put("dontDustirbUntil", String.valueOf(l));
            }
            String str = gzeVar.c;
            if (str != null) {
                yrVar.put("dialogsPushNotification", str);
            }
            String str2 = gzeVar.d;
            if (str2 != null) {
                yrVar.put("chatsPushNotification", str2);
            }
            String str3 = gzeVar.e;
            if (str3 != null) {
                yrVar.put("pushSound", str3);
            }
            String str4 = gzeVar.f;
            if (str4 != null) {
                yrVar.put("dialogsPushSound", str4);
            }
            String str5 = gzeVar.g;
            if (str5 != null) {
                yrVar.put("chatsPushSound", str5);
            }
            Boolean bool2 = gzeVar.h;
            if (bool2 != null) {
                yrVar.put("hiddenOnline", String.valueOf(bool2));
            }
            Integer num = gzeVar.i;
            if (num != null) {
                yrVar.put("led", String.valueOf(num));
            }
            Integer num2 = gzeVar.j;
            if (num2 != null) {
                yrVar.put("dialogsLed", String.valueOf(num2));
            }
            Integer num3 = gzeVar.k;
            if (num3 != null) {
                yrVar.put("chatsLed", String.valueOf(num3));
            }
            Boolean bool3 = gzeVar.l;
            if (bool3 != null) {
                yrVar.put("vibration", String.valueOf(bool3));
            }
            Boolean bool4 = gzeVar.m;
            if (bool4 != null) {
                yrVar.put("dialogsVibration", String.valueOf(bool4));
            }
            Boolean bool5 = gzeVar.n;
            if (bool5 != null) {
                yrVar.put("chatsVibration", String.valueOf(bool5));
            }
            int i = gzeVar.o;
            if (i != 0) {
                yrVar.put("chatsInvite", sxe.k(i));
            }
            int i2 = gzeVar.p;
            if (i2 != 0) {
                yrVar.put("incomingCall", sxe.k(i2));
            }
            fze fzeVar = gzeVar.q;
            if (fzeVar != null) {
                yrVar.put("inactiveTTL", fzeVar.a);
            }
            int i3 = gzeVar.r;
            if (i3 != 0) {
                yrVar.put("groupChatCallNotificationStatus", sxe.j(i3));
            }
            int i4 = gzeVar.s;
            if (i4 != 0) {
                yrVar.put("suggestStickersStatus", sxe.l(i4));
            }
            Boolean bool6 = gzeVar.t;
            if (bool6 != null) {
                yrVar.put("audioTranscriptionEnabled", String.valueOf(bool6));
            }
            Boolean bool7 = gzeVar.u;
            if (bool7 != null) {
                yrVar.put("safeMode", String.valueOf(bool7));
            }
            config.userSettings = yrVar;
        }
        List list2 = this.z0;
        if (list2 != null && (list = this.y0) != null) {
            a[] aVarArr = new a[list.size()];
            String[] strArr = new String[list2.size()];
            for (int i5 = 0; i5 < list2.size(); i5++) {
                strArr[i5] = (String) list2.get(i5);
            }
            for (int i6 = 0; i6 < list.size(); i6++) {
                a aVar = new a();
                s72 s72Var = (s72) list.get(i6);
                aVar.a = s72Var.a;
                aVar.b = s72Var.b;
                Set set = s72Var.Y;
                String[] strArr2 = new String[set.size()];
                r72[] r72VarArr = (r72[]) set.toArray(new r72[0]);
                for (int i7 = 0; i7 < set.size(); i7++) {
                    strArr2[i7] = r72VarArr[i7].name();
                }
                aVar.f = strArr2;
                aVar.g = s72Var.Z;
                Set set2 = s72Var.X;
                long[] jArr = new long[set2.size()];
                Long[] lArr = (Long[]) set2.toArray(new Long[0]);
                for (int i8 = 0; i8 < set2.size(); i8++) {
                    jArr[i8] = lArr[i8].longValue();
                }
                aVar.e = jArr;
                String str6 = s72Var.c;
                if (str6 == null || str6.isEmpty()) {
                    str6 = "NO_EMOJI";
                }
                aVar.c = str6;
                Set set3 = s72Var.o;
                long[] jArr2 = new long[set3.size()];
                Long[] lArr2 = (Long[]) set3.toArray(new Long[0]);
                for (int i9 = 0; i9 < set3.size(); i9++) {
                    jArr2[i9] = lArr2[i9].longValue();
                }
                aVar.d = jArr2;
                aVar.h = gp8.c(fu7.u(s72Var.w0));
                aVar.i = s72Var.x0;
                aVar.j = z3d.o(s72Var.y0);
                aVar.k = z3d.q(s72Var.z0);
                aVar.l = z3d.p(s72Var.A0);
                aVarArr[i6] = aVar;
            }
            config.folders = aVarArr;
            config.excludedFolders = strArr;
        }
        config.syncChatIds = this.w0;
        return gr8.toByteArray(config);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.Z;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0170  */
    @Override // defpackage.ol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ibe i() {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja3.i():ibe");
    }

    public final String u() {
        if (!this.X || !((fb6) ((tf4) ((rf4) this.c.b.getValue())).g).a()) {
            return null;
        }
        String strD = ((b9e) ((tf4) ((rf4) this.c.b.getValue())).i.getValue()).d();
        if (r1g.p(strD)) {
            return null;
        }
        return strD;
    }
}
