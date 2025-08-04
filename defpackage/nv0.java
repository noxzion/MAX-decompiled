package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import okhttp3.internal.connection.RouteException;
import org.apache.http.HttpStatus;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class nv0 implements kz6 {
    public static final nv0 b = new nv0(1);
    public final /* synthetic */ int a;

    public /* synthetic */ nv0(int i) {
        this.a = i;
    }

    @Override // defpackage.kz6
    public final xbc a(e1c e1cVar) throws IOException {
        ye6 ye6Var;
        int i = 6;
        Object obj = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                System.currentTimeMillis();
                lac lacVar = (lac) e1cVar.i;
                b2b b2bVar = new b2b(lacVar, obj, z, i);
                if (lacVar != null) {
                    dv0 dv0VarL = lacVar.a;
                    if (dv0VarL == null) {
                        int i2 = dv0.n;
                        dv0VarL = udd.L(lacVar.d);
                        lacVar.a = dv0VarL;
                    }
                    if (dv0VarL.j) {
                        b2bVar = new b2b(obj, obj, z, i);
                    }
                }
                y0c y0cVar = (y0c) e1cVar.f;
                if (!(y0cVar instanceof y0c)) {
                    y0cVar = null;
                }
                if (y0cVar != null) {
                    j06 j06Var = y0cVar.b;
                }
                lac lacVar2 = (lac) b2bVar.b;
                xbc xbcVar = (xbc) b2bVar.c;
                if (lacVar2 == null && xbcVar == null) {
                    wbc wbcVar = new wbc();
                    wbcVar.a = lacVar;
                    wbcVar.b = vhb.HTTP_1_1;
                    wbcVar.c = HttpStatus.SC_GATEWAY_TIMEOUT;
                    wbcVar.d = "Unsatisfiable Request (only-if-cached)";
                    wbcVar.g = nze.c;
                    wbcVar.k = -1L;
                    wbcVar.l = System.currentTimeMillis();
                    return wbcVar.a();
                }
                if (lacVar2 == null) {
                    wbc wbcVarN = xbcVar.n();
                    xbc xbcVarC = gk9.c(xbcVar);
                    wbc.b(xbcVarC, "cacheResponse");
                    wbcVarN.i = xbcVarC;
                    return wbcVarN.a();
                }
                xbc xbcVarD = e1cVar.d(lacVar2);
                if (xbcVar != null) {
                    if (xbcVarD.o == 304) {
                        wbc wbcVarN2 = xbcVar.n();
                        ArrayList arrayList = new ArrayList(20);
                        ye6 ye6Var2 = xbcVar.Y;
                        int size = ye6Var2.size();
                        int i3 = 0;
                        while (true) {
                            ye6 ye6Var3 = xbcVarD.Y;
                            if (i3 >= size) {
                                int size2 = ye6Var3.size();
                                for (int i4 = 0; i4 < size2; i4++) {
                                    String strB = ye6Var3.b(i4);
                                    if (!HTTP.CONTENT_LEN.equalsIgnoreCase(strB) && !HTTP.CONTENT_ENCODING.equalsIgnoreCase(strB) && !HTTP.CONTENT_TYPE.equalsIgnoreCase(strB) && gk9.g(strB)) {
                                        String strD = ye6Var3.d(i4);
                                        arrayList.add(strB);
                                        arrayList.add(h0e.B0(strD).toString());
                                    }
                                }
                                Object[] array = arrayList.toArray(new String[0]);
                                if (array == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                                xe6 xe6Var = new xe6(0);
                                u23.M(xe6Var.a, (String[]) array);
                                wbcVarN2.f = xe6Var;
                                wbcVarN2.k = xbcVarD.z0;
                                wbcVarN2.l = xbcVarD.A0;
                                xbc xbcVarC2 = gk9.c(xbcVar);
                                wbc.b(xbcVarC2, "cacheResponse");
                                wbcVarN2.i = xbcVarC2;
                                xbc xbcVarC3 = gk9.c(xbcVarD);
                                wbc.b(xbcVarC3, "networkResponse");
                                wbcVarN2.h = xbcVarC3;
                                wbcVarN2.a();
                                xbcVarD.Z.close();
                                throw null;
                            }
                            String strB2 = ye6Var2.b(i3);
                            String strD2 = ye6Var2.d(i3);
                            if ("Warning".equalsIgnoreCase(strB2)) {
                                ye6Var = ye6Var2;
                                if (!p0e.Q(strD2, "1", false)) {
                                }
                                i3++;
                                ye6Var2 = ye6Var;
                            } else {
                                ye6Var = ye6Var2;
                            }
                            if (HTTP.CONTENT_LEN.equalsIgnoreCase(strB2) || HTTP.CONTENT_ENCODING.equalsIgnoreCase(strB2) || HTTP.CONTENT_TYPE.equalsIgnoreCase(strB2) || !gk9.g(strB2) || ye6Var3.a(strB2) == null) {
                                arrayList.add(strB2);
                                arrayList.add(h0e.B0(strD2).toString());
                            }
                            i3++;
                            ye6Var2 = ye6Var;
                        }
                    } else {
                        f1c f1cVar = xbcVar.Z;
                        if (f1cVar != null) {
                            nze.c(f1cVar);
                        }
                    }
                }
                wbc wbcVarN3 = xbcVarD.n();
                xbc xbcVarC4 = gk9.c(xbcVar);
                wbc.b(xbcVarC4, "cacheResponse");
                wbcVarN3.i = xbcVarC4;
                xbc xbcVarC5 = gk9.c(xbcVarD);
                wbc.b(xbcVarC5, "networkResponse");
                wbcVarN3.h = xbcVarC5;
                return wbcVarN3.a();
            default:
                y0c y0cVar2 = (y0c) e1cVar.f;
                synchronized (y0cVar2) {
                    try {
                        if (!y0cVar2.A0) {
                            throw new IllegalStateException("released".toString());
                        }
                        if (!(!y0cVar2.z0)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        if (!(!y0cVar2.y0)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                n15 n15Var = y0cVar2.Y;
                qw9 qw9Var = y0cVar2.E0;
                n15Var.getClass();
                try {
                    m15 m15VarJ = n15Var.a(e1cVar.c, e1cVar.d, e1cVar.e, qw9Var.P0, qw9Var.Y, !hhd.f(((lac) e1cVar.i).c, HttpGet.METHOD_NAME)).j(qw9Var, e1cVar);
                    j06 j06Var2 = j06.o;
                    pd pdVar = new pd();
                    pdVar.c = y0cVar2;
                    pdVar.o = j06Var2;
                    pdVar.X = n15Var;
                    pdVar.Y = m15VarJ;
                    pdVar.b = m15VarJ.f();
                    y0cVar2.x0 = pdVar;
                    y0cVar2.C0 = pdVar;
                    synchronized (y0cVar2) {
                        y0cVar2.y0 = true;
                        y0cVar2.z0 = true;
                    }
                    if (y0cVar2.B0) {
                        throw new IOException("Canceled");
                    }
                    return e1c.c(e1cVar, 0, pdVar, null, 61).d((lac) e1cVar.i);
                } catch (IOException e) {
                    n15Var.b(e);
                    throw new RouteException(e);
                } catch (RouteException e2) {
                    n15Var.b(e2.a);
                    throw e2;
                }
        }
    }
}
