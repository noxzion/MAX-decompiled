package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.json.JSONArray;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class sh extends lz4 {
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh(aec aecVar, int i) {
        super(aecVar);
        this.o = i;
    }

    @Override // defpackage.lz4
    public final void A(yz5 yz5Var, Object obj) {
        String str;
        int i;
        switch (this.o) {
            case 0:
                ii iiVar = (ii) obj;
                yz5Var.j(1, iiVar.a);
                yz5Var.j(2, iiVar.b);
                String str2 = iiVar.c;
                if (str2 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str2);
                }
                String str3 = iiVar.d;
                if (str3 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str3);
                }
                String str4 = iiVar.e;
                if (str4 == null) {
                    yz5Var.W(5);
                } else {
                    yz5Var.f(5, str4);
                }
                Long l = iiVar.f;
                if (l == null) {
                    yz5Var.W(6);
                } else {
                    yz5Var.j(6, l.longValue());
                }
                String str5 = iiVar.g;
                if (str5 == null) {
                    yz5Var.W(7);
                    return;
                } else {
                    yz5Var.f(7, str5);
                    return;
                }
            case 1:
                nj njVar = (nj) obj;
                yz5Var.j(1, njVar.a);
                String str6 = njVar.b;
                if (str6 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str6);
                }
                String str7 = njVar.c;
                if (str7 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str7);
                }
                String str8 = njVar.d;
                if (str8 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str8);
                }
                yz5Var.j(5, njVar.e);
                String string = new JSONArray((Collection<?>) njVar.f).toString();
                if (string == null) {
                    yz5Var.W(6);
                    return;
                } else {
                    yz5Var.f(6, string);
                    return;
                }
            case 2:
                pa1 pa1Var = (pa1) obj;
                String str9 = pa1Var.a;
                if (str9 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str9);
                }
                String str10 = pa1Var.b;
                if (str10 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str10);
                }
                yz5Var.j(3, pa1Var.c);
                return;
            case 3:
                ij3 ij3Var = (ij3) obj;
                yz5Var.j(1, ij3Var.a);
                yz5Var.j(2, ij3Var.b);
                yz5Var.j(3, ij3Var.c);
                yz5Var.j(4, ij3Var.d);
                yz5Var.k(5, ij3Var.e.d());
                return;
            case 4:
                hr1.r(obj);
                throw null;
            case 5:
                ne4 ne4Var = (ne4) obj;
                String str11 = ne4Var.a;
                if (str11 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str11);
                }
                String str12 = ne4Var.b;
                if (str12 == null) {
                    yz5Var.W(2);
                    return;
                } else {
                    yz5Var.f(2, str12);
                    return;
                }
            case 6:
                hm4 hm4Var = (hm4) obj;
                String str13 = hm4Var.b;
                if (str13 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str13);
                }
                yz5Var.j(2, hm4Var.c);
                yz5Var.j(3, hr1.t(hm4Var.d));
                zl4 zl4Var = hm4Var.a;
                yz5Var.j(4, zl4Var.a);
                String str14 = zl4Var.b;
                if (str14 == null) {
                    yz5Var.W(5);
                } else {
                    yz5Var.f(5, str14);
                }
                l10 l10Var = hm4Var.e;
                if (l10Var != null) {
                    yz5Var.j(6, l10Var.a.b);
                    yz5Var.h(7, l10Var.b);
                    yz5Var.h(8, l10Var.c);
                    yz5Var.j(9, l10Var.d ? 1L : 0L);
                    return;
                }
                yz5Var.W(6);
                yz5Var.W(7);
                yz5Var.W(8);
                yz5Var.W(9);
                return;
            case 7:
                m95 m95Var = (m95) obj;
                yz5Var.j(1, m95Var.a);
                yz5Var.j(2, m95Var.b);
                return;
            case 8:
                t85 t85Var = (t85) obj;
                yz5Var.j(1, t85Var.a);
                yz5Var.j(2, t85Var.b);
                return;
            case 9:
                oa5 oa5Var = (oa5) obj;
                yz5Var.j(1, oa5Var.a);
                yz5Var.j(2, oa5Var.b);
                yz5Var.j(3, oa5Var.c);
                yz5Var.j(4, oa5Var.d != 0 ? hr1.t(r2) : 0);
                Long l2 = oa5Var.e;
                if (l2 == null) {
                    yz5Var.W(5);
                } else {
                    yz5Var.j(5, l2.longValue());
                }
                yz5Var.j(6, oa5Var.f);
                Long l3 = oa5Var.g;
                if (l3 == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.j(7, l3.longValue());
                }
                String str15 = oa5Var.h;
                if (str15 == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.f(8, str15);
                }
                yz5Var.j(9, oa5Var.i);
                yz5Var.j(10, oa5Var.j);
                String str16 = oa5Var.k;
                if (str16 == null) {
                    yz5Var.W(11);
                } else {
                    yz5Var.f(11, str16);
                }
                yz5Var.j(12, oa5Var.l);
                yz5Var.j(13, oa5Var.m);
                return;
            case 10:
                fb5 fb5Var = (fb5) obj;
                yz5Var.j(1, fb5Var.a);
                yz5Var.j(2, fb5Var.b);
                return;
            case 11:
                at8 at8Var = (at8) obj;
                String str17 = at8Var.b;
                if (str17 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str17);
                }
                yz5Var.j(2, at8Var.c);
                yz5Var.j(3, hr1.t(at8Var.d));
                ir1 ir1Var = at8Var.a;
                yz5Var.j(4, ir1Var.a);
                yz5Var.j(5, ir1Var.b);
                String str18 = (String) ir1Var.c;
                if (str18 == null) {
                    yz5Var.W(6);
                } else {
                    yz5Var.f(6, str18);
                }
                l10 l10Var2 = at8Var.e;
                if (l10Var2 != null) {
                    yz5Var.j(7, l10Var2.a.b);
                    yz5Var.h(8, l10Var2.b);
                    yz5Var.h(9, l10Var2.c);
                    yz5Var.j(10, l10Var2.d ? 1L : 0L);
                    return;
                }
                yz5Var.W(7);
                yz5Var.W(8);
                yz5Var.W(9);
                yz5Var.W(10);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                cb5 cb5Var = (cb5) obj;
                yz5Var.j(1, cb5Var.a);
                yz5Var.j(2, cb5Var.b);
                gb5 gb5Var = cb5Var.c;
                String str19 = gb5Var != null ? gb5Var.a : null;
                if (str19 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str19);
                }
                String str20 = cb5Var.d;
                if (str20 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str20);
                }
                String str21 = cb5Var.e;
                if (str21 == null) {
                    yz5Var.W(5);
                } else {
                    yz5Var.f(5, str21);
                }
                yz5Var.j(6, cb5Var.f);
                yz5Var.j(7, cb5Var.g);
                String str22 = cb5Var.h;
                if (str22 == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.f(8, str22);
                }
                yz5Var.j(9, cb5Var.i);
                String str23 = cb5Var.j;
                if (str23 == null) {
                    yz5Var.W(10);
                } else {
                    yz5Var.f(10, str23);
                }
                String str24 = cb5Var.k;
                if (str24 == null) {
                    yz5Var.W(11);
                } else {
                    yz5Var.f(11, str24);
                }
                yz5Var.j(12, cb5Var.l ? 1L : 0L);
                yz5Var.j(13, cb5Var.m ? 1L : 0L);
                return;
            case 13:
                jp9 jp9Var = (jp9) obj;
                yz5Var.j(1, jp9Var.a);
                yz5Var.j(2, jp9Var.b);
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                rr9 rr9Var = (rr9) obj;
                yz5Var.j(1, rr9Var.a);
                yz5Var.j(2, rr9Var.b);
                yz5Var.j(3, rr9Var.c);
                Boolean bool = rr9Var.d;
                if ((bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0)) == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.j(4, r3.intValue());
                }
                ep4 ep4Var = rr9Var.e;
                String str25 = ep4Var != null ? ep4Var.a : null;
                if (str25 == null) {
                    yz5Var.W(5);
                    return;
                } else {
                    yz5Var.f(5, str25);
                    return;
                }
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                joa joaVar = (joa) obj;
                yz5Var.j(1, joaVar.a);
                yz5Var.j(2, joaVar.b);
                yz5Var.j(3, joaVar.c);
                String str26 = joaVar.d;
                if (str26 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str26);
                }
                yz5Var.j(5, joaVar.e);
                String str27 = joaVar.f;
                if (str27 == null) {
                    yz5Var.W(6);
                } else {
                    yz5Var.f(6, str27);
                }
                String str28 = joaVar.g;
                if (str28 == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.f(7, str28);
                }
                String str29 = joaVar.h;
                if (str29 == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.f(8, str29);
                }
                String str30 = joaVar.i;
                if (str30 == null) {
                    yz5Var.W(9);
                } else {
                    yz5Var.f(9, str30);
                }
                yz5Var.j(10, hr1.t(joaVar.j));
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                a2b a2bVar = (a2b) obj;
                String str31 = a2bVar.a;
                if (str31 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str31);
                }
                Long l4 = a2bVar.b;
                if (l4 == null) {
                    yz5Var.W(2);
                    return;
                } else {
                    yz5Var.j(2, l4.longValue());
                    return;
                }
            case LangUtils.HASH_SEED /* 17 */:
                wzb wzbVar = (wzb) obj;
                String str32 = wzbVar.a;
                if (str32 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str32);
                }
                yz5Var.j(2, wzbVar.b);
                String string2 = new JSONArray((Collection<?>) wzbVar.c).toString();
                if (string2 == null) {
                    yz5Var.W(3);
                    return;
                } else {
                    yz5Var.f(3, string2);
                    return;
                }
            case 18:
                c2c c2cVar = (c2c) obj;
                yz5Var.j(1, c2cVar.a);
                yz5Var.j(2, c2cVar.b.a);
                yz5Var.j(3, c2cVar.c);
                yz5Var.j(4, c2cVar.d);
                le4 le4Var = c2cVar.e;
                if (le4Var != null) {
                    yz5Var.j(5, le4Var.a);
                } else {
                    yz5Var.W(5);
                }
                wu4 wu4Var = c2cVar.f;
                if (wu4Var == null || (str = wu4Var.a) == null) {
                    yz5Var.W(6);
                } else {
                    yz5Var.f(6, str);
                }
                xw2 xw2Var = c2cVar.g;
                if (xw2Var == null) {
                    yz5Var.W(7);
                    yz5Var.W(8);
                    return;
                }
                byte[] bArr = (byte[]) xw2Var.c;
                if (bArr == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.k(7, bArr);
                }
                yz5Var.j(8, xw2Var.b);
                return;
            case 19:
                hdc hdcVar = (hdc) obj;
                String str33 = hdcVar.a;
                if (str33 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str33);
                }
                String str34 = hdcVar.b;
                if (str34 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str34);
                }
                String str35 = hdcVar.c;
                if (str35 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str35);
                }
                yz5Var.j(4, hdcVar.d);
                yz5Var.f(5, kjd.s(hdcVar.e));
                yz5Var.j(6, hdcVar.f ? 1L : 0L);
                yz5Var.j(7, hdcVar.g ? 1L : 0L);
                List list = hdcVar.h;
                byte[] bArrB = list != null ? gp8.b(list) : null;
                if (bArrB == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.k(8, bArrB);
                }
                Long l5 = hdcVar.i;
                if (l5 == null) {
                    yz5Var.W(9);
                } else {
                    yz5Var.j(9, l5.longValue());
                }
                Map map = hdcVar.j;
                byte[] byteArray = map != null ? gr8.toByteArray(z3d.o(map)) : null;
                if (byteArray == null) {
                    yz5Var.W(10);
                } else {
                    yz5Var.k(10, byteArray);
                }
                List list2 = hdcVar.k;
                byte[] byteArray2 = list2 != null ? gr8.toByteArray(z3d.q(list2)) : null;
                if (byteArray2 == null) {
                    yz5Var.W(11);
                } else {
                    yz5Var.k(11, byteArray2);
                }
                Set set = hdcVar.l;
                byte[] byteArray3 = set != null ? gr8.toByteArray(z3d.p(set)) : null;
                if (byteArray3 == null) {
                    yz5Var.W(12);
                } else {
                    yz5Var.k(12, byteArray3);
                }
                yz5Var.j(13, hdcVar.m ? 1L : 0L);
                return;
            case 20:
                z22 z22Var = (z22) obj;
                yz5Var.j(1, z22Var.a);
                String str36 = z22Var.b;
                if (str36 == null) {
                    yz5Var.W(2);
                    return;
                } else {
                    yz5Var.f(2, str36);
                    return;
                }
            case 21:
                yz5Var.j(1, ((vwc) obj).a);
                yz5Var.j(2, hr1.t(r1.b));
                return;
            case 22:
                rqd rqdVar = (rqd) obj;
                yz5Var.j(1, rqdVar.a);
                yz5Var.j(2, wn6.d(rqdVar.b));
                Protos.LogEvent logEvent = new Protos.LogEvent();
                ln7 ln7Var = rqdVar.c;
                logEvent.time = ln7Var.a;
                logEvent.type = ln7Var.c;
                logEvent.event = ln7Var.d;
                Map map2 = ln7Var.e;
                if (map2 != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        jjd.O(map2, byteArrayOutputStream);
                        logEvent.params = byteArrayOutputStream.toByteArray();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                logEvent.userId = ln7Var.b;
                logEvent.sessionId = ln7Var.f;
                yz5Var.k(3, gr8.toByteArray(logEvent));
                yz5Var.j(4, rqdVar.d ? 1L : 0L);
                return;
            case 23:
                cud cudVar = (cud) obj;
                yz5Var.j(1, cudVar.a);
                String str37 = cudVar.b;
                if (str37 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str37);
                }
                String str38 = cudVar.c;
                if (str38 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str38);
                }
                yz5Var.j(4, cudVar.d);
                yz5Var.j(5, cudVar.e);
                yz5Var.j(6, cudVar.f);
                String str39 = cudVar.g;
                if (str39 == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.f(7, str39);
                }
                String string3 = new JSONArray((Collection<?>) cudVar.h).toString();
                if (string3 == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.f(8, string3);
                }
                yz5Var.j(9, cudVar.i ? 1L : 0L);
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                ftd ftdVar = (ftd) obj;
                yz5Var.j(1, ftdVar.a);
                yz5Var.j(2, ftdVar.b);
                yz5Var.j(3, ftdVar.c);
                yz5Var.j(4, ftdVar.d);
                String str40 = ftdVar.e;
                if (str40 == null) {
                    yz5Var.W(5);
                } else {
                    yz5Var.f(5, str40);
                }
                yz5Var.j(6, ftdVar.f);
                String str41 = ftdVar.g;
                if (str41 == null) {
                    yz5Var.W(7);
                } else {
                    yz5Var.f(7, str41);
                }
                String str42 = ftdVar.h;
                if (str42 == null) {
                    yz5Var.W(8);
                } else {
                    yz5Var.f(8, str42);
                }
                String str43 = ftdVar.i;
                if (str43 == null) {
                    yz5Var.W(9);
                } else {
                    yz5Var.f(9, str43);
                }
                yz5Var.f(10, o23.c0(ftdVar.j, ",", null, null, null, 62));
                int i2 = ftdVar.k;
                if (i2 == 1) {
                    i = 0;
                } else if (i2 == 2) {
                    i = 10;
                } else if (i2 == 3) {
                    i = 20;
                } else {
                    if (i2 != 4) {
                        throw null;
                    }
                    i = 40;
                }
                yz5Var.j(11, i);
                yz5Var.j(12, ftdVar.l);
                String str44 = ftdVar.m;
                if (str44 == null) {
                    yz5Var.W(13);
                } else {
                    yz5Var.f(13, str44);
                }
                yz5Var.j(14, ftdVar.n ? 1L : 0L);
                yz5Var.j(15, c3d.b(ftdVar.o));
                String str45 = ftdVar.p;
                if (str45 == null) {
                    yz5Var.W(16);
                    return;
                } else {
                    yz5Var.f(16, str45);
                    return;
                }
            case 25:
                String str46 = ((i8e) obj).a;
                if (str46 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str46);
                }
                yz5Var.j(2, r1.b);
                yz5Var.j(3, r1.c);
                return;
            case 26:
                gwe gweVar = (gwe) obj;
                String str47 = gweVar.b;
                if (str47 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str47);
                }
                String str48 = gweVar.c;
                if (str48 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str48);
                }
                String str49 = gweVar.d;
                if (str49 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str49);
                }
                String str50 = gweVar.e;
                if (str50 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str50);
                }
                yz5Var.h(5, gweVar.f);
                yz5Var.j(6, gweVar.g);
                yz5Var.j(7, gweVar.h.a);
                yz5Var.j(8, gweVar.j);
                tu1 tu1Var = gweVar.a;
                String str51 = (String) tu1Var.c;
                if (str51 == null) {
                    yz5Var.W(9);
                } else {
                    yz5Var.f(9, str51);
                }
                yz5Var.j(10, tu1Var.b);
                yz5Var.j(11, hr1.t(tu1Var.a));
                pxe pxeVar = gweVar.i;
                if (pxeVar == null) {
                    yz5Var.W(12);
                    yz5Var.W(13);
                    return;
                }
                String str52 = pxeVar.a;
                if (str52 == null) {
                    yz5Var.W(12);
                } else {
                    yz5Var.f(12, str52);
                }
                yz5Var.j(13, pxeVar.b);
                return;
            case 27:
                c3f c3fVar = (c3f) obj;
                yz5Var.j(1, c3fVar.b ? 1L : 0L);
                String str53 = c3fVar.c;
                if (str53 == null) {
                    yz5Var.W(2);
                } else {
                    yz5Var.f(2, str53);
                }
                String str54 = c3fVar.d;
                if (str54 == null) {
                    yz5Var.W(3);
                } else {
                    yz5Var.f(3, str54);
                }
                b3f b3fVar = c3fVar.a;
                String str55 = b3fVar.a;
                if (str55 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str55);
                }
                yz5Var.j(5, b3fVar.b.b);
                yz5Var.h(6, b3fVar.c);
                yz5Var.h(7, b3fVar.d);
                yz5Var.j(8, b3fVar.e ? 1L : 0L);
                return;
            case 28:
                ahf ahfVar = (ahf) obj;
                yz5Var.j(1, ahfVar.a);
                yz5Var.j(2, ahfVar.b);
                yz5Var.j(3, ahfVar.c);
                String str56 = ahfVar.d;
                if (str56 == null) {
                    yz5Var.W(4);
                } else {
                    yz5Var.f(4, str56);
                }
                yz5Var.j(5, ahfVar.e ? 1L : 0L);
                yz5Var.j(6, ahfVar.f ? 1L : 0L);
                return;
            default:
                ntf ntfVar = (ntf) obj;
                String str57 = ntfVar.a;
                if (str57 == null) {
                    yz5Var.W(1);
                } else {
                    yz5Var.f(1, str57);
                }
                String str58 = ntfVar.b;
                if (str58 == null) {
                    yz5Var.W(2);
                    return;
                } else {
                    yz5Var.f(2, str58);
                    return;
                }
        }
    }

    @Override // defpackage.v2
    public final String g() {
        switch (this.o) {
            case 0:
                return "INSERT OR REPLACE INTO `animoji` (`id`,`update_time`,`emoji`,`lottie_url`,`lottie_play_url`,`set_id`,`icon_url`) VALUES (?,?,?,?,?,?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `animoji_set` (`id`,`name`,`icon_url`,`icon_lottie_url`,`update_time`,`animoji_ids`) VALUES (?,?,?,?,?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `call_links` (`conversation_id`,`join_link`,`started_at`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR REPLACE INTO `contacts` (`id`,`server_id`,`presence`,`presence_type`,`data`) VALUES (nullif(?, 0),?,?,?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `default_emoji` (`emoji`,`default_value`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 6:
                return "INSERT OR REPLACE INTO `draft_uploads` (`path`,`last_modified`,`upload_type`,`chat_id`,`attach_id`,`video_quality`,`video_start_trim_position`,`video_end_trim_position`,`mute`) VALUES (?,?,?,?,?,?,?,?,?)";
            case 7:
                return "INSERT OR REPLACE INTO `favorite_sticker_sets` (`id`,`index`) VALUES (?,?)";
            case 8:
                return "INSERT OR REPLACE INTO `favorite_stickers` (`id`,`index`) VALUES (?,?)";
            case 9:
                return "INSERT OR REPLACE INTO `fcm_notifications_analytics` (`push_id`,`chat_id`,`msg_id`,`analytics_status`,`suid`,`content_length`,`sent_time`,`event_key`,`fcm_sent_time`,`received_time`,`push_type`,`time`,`created_time`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 10:
                return "INSERT OR REPLACE INTO `fcm_notifications_history` (`chat_id`,`last_notify_msg_id`) VALUES (?,?)";
            case 11:
                return "INSERT OR REPLACE INTO `message_uploads` (`path`,`last_modified`,`upload_type`,`message_id`,`chat_id`,`attach_id`,`video_quality`,`video_start_trim_position`,`video_end_trim_position`,`mute`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return "INSERT OR REPLACE INTO `fcm_notifications` (`chat_id`,`message_id`,`type`,`chat_title`,`sender_user_name`,`sender_user_id`,`time`,`text`,`push_id`,`event_key`,`large_image_url`,`fire_m`,`has_any_error`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 13:
                return "INSERT OR REPLACE INTO `notifications_read_marks` (`chat_id`,`mark`) VALUES (?,?)";
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return "INSERT OR IGNORE INTO `notifications_tracker_messages` (`chat_id`,`message_id`,`time`,`fcm`,`drop_reason`) VALUES (?,?,?,?,?)";
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return "INSERT OR ABORT INTO `phones` (`id`,`phonebook_id`,`contact_id`,`phone`,`server_phone`,`email`,`first_name`,`last_name`,`avatar_path`,`type`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case LangUtils.HASH_SEED /* 17 */:
                return "INSERT OR REPLACE INTO `reactions_section` (`id`,`update_time`,`reactions`) VALUES (?,?,?)";
            case 18:
                return "INSERT OR REPLACE INTO `recent` (`id`,`recent_type`,`recent_time`,`server_id`,`sticker_id`,`emoji`,`gif`,`gif_id`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            case 19:
                return "INSERT OR REPLACE INTO `chat_folder` (`id`,`title`,`emoji`,`order`,`filters`,`isHiddenForAllFolder`,`hideIfEmpty`,`elements`,`creatorId`,`filterSubjects`,`widgets`,`options`,`isRemoved`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 20:
                return "INSERT OR REPLACE INTO `folder_and_chats` (`chatId`,`folderId`) VALUES (?,?)";
            case 21:
                return "INSERT OR REPLACE INTO `selected_mentions` (`id`,`selectedMentionType`) VALUES (?,?)";
            case 22:
                return "INSERT OR ABORT INTO `events` (`id`,`status`,`entry`,`isCritical`) VALUES (nullif(?, 0),?,?,?)";
            case 23:
                return "INSERT OR REPLACE INTO `sticker_sets` (`id`,`name`,`icon_url`,`author_id`,`created_time`,`updated_time`,`link`,`stickers`,`draft`) VALUES (?,?,?,?,?,?,?,?,?)";
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return "INSERT OR REPLACE INTO `stickers` (`id`,`sticker_id`,`width`,`height`,`url`,`update_time`,`mp4_url`,`first_url`,`preview_url`,`tags`,`sticker_type`,`set_id`,`lottie_url`,`audio`,`author_type`,`video_url`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 25:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 26:
                return "INSERT OR REPLACE INTO `uploads` (`attach_local_id`,`prepared_path`,`file_name`,`upload_url`,`upload_progress`,`total_bytes`,`upload_status`,`created_time`,`path`,`last_modified`,`upload_type`,`photo_token`,`attach_id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 27:
                return "INSERT OR REPLACE INTO `video_conversions` (`finished`,`prepared_path`,`result_path`,`source_uri`,`quality`,`start_trim_position`,`end_trim_position`,`mute`) VALUES (?,?,?,?,?,?,?,?)";
            case 28:
                return "INSERT OR REPLACE INTO `webapp_biometry` (`id`,`user_id`,`bot_id`,`token`,`access_requested`,`access_granted`) VALUES (nullif(?, 0),?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }
}
