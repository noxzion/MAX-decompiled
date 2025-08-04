package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class py7 implements mh9 {
    public final qqd a;
    public final axb b;
    public final eje c;
    public final xwb d;
    public final ct3 e;
    public long f;
    public int g;
    public int h;
    public final my7 i;
    public ema j;
    public int k;
    public final CopyOnWriteArrayList l;

    public py7(qqd qqdVar, my7 my7Var, axb axbVar, eje ejeVar, xwb xwbVar, ct3 ct3Var) {
        my7 my7Var2;
        this.a = qqdVar;
        this.b = axbVar;
        this.c = ejeVar;
        this.d = xwbVar;
        this.e = ct3Var;
        if (my7Var != null) {
            ky7 ky7Var = my7Var.a;
            double d = ky7Var.e;
            if (d <= 0.0d) {
                String str = "Invalid badNetwork.rttLeaveLevel2Mode: " + d + " Must be >= 0";
                xwbVar.reportException("MediaAdaptation", str, new RuntimeException(str));
            } else {
                double d2 = ky7Var.d;
                if (d2 <= 0.0d) {
                    String str2 = "Invalid badNetwork.rttEnterLevel2Mode: " + d2 + " Must be >= 0";
                    xwbVar.reportException("MediaAdaptation", str2, new RuntimeException(str2));
                } else {
                    double d3 = ky7Var.a;
                    if (d3 <= 0.0d) {
                        String str3 = "Invalid badNetwork.rttThreshold: " + d3 + " Must be >= 0";
                        xwbVar.reportException("MediaAdaptation", str3, new RuntimeException(str3));
                    } else if (d3 >= d2) {
                        String str4 = "Invalid badNetwork.rttThreshold: " + d3 + " Must be < badNetwork.rttEnterLevel2Mode (" + d2 + ")";
                        xwbVar.reportException("MediaAdaptation", str4, new RuntimeException(str4));
                    } else if (d >= d2) {
                        String str5 = "Invalid badNetwork.rttLeaveLevel2Mode: " + d + " Must be < badNetwork.rttEnterLevel2Mode (" + d2 + ")";
                        xwbVar.reportException("MediaAdaptation", str5, new RuntimeException(str5));
                    } else {
                        double d4 = ky7Var.b;
                        if (d4 <= 0.0d) {
                            String str6 = "Invalid badNetwork.lostPacketsLimitForRttBelowLowBound: " + d4 + " Must be >= 0";
                            xwbVar.reportException("MediaAdaptation", str6, new RuntimeException(str6));
                        } else {
                            double d5 = ky7Var.c;
                            if (d5 <= 0.0d) {
                                String str7 = "Invalid badNetwork.lostPacketsLimitForRttAboveLowBound: " + d5 + " Must be >= 0";
                                xwbVar.reportException("MediaAdaptation", str7, new RuntimeException(str7));
                            } else {
                                my7Var2 = my7Var;
                                ly7 ly7Var = my7Var2.b;
                                double d6 = ly7Var.a;
                                double d7 = ly7Var.c;
                                if (d6 >= d7) {
                                    String str8 = "Invalid goodNetwork.rttLowBound: " + d6 + " Must be < goodNetwork.rttHighBound (" + d7 + ")";
                                    xwbVar.reportException("MediaAdaptation", str8, new RuntimeException(str8));
                                } else {
                                    double d8 = ly7Var.b;
                                    if (d8 <= 0.0d) {
                                        String str9 = "Invalid badNetwork.lostPacketsLimitForRttLowBound: " + d8 + " Must be >= 0";
                                        xwbVar.reportException("MediaAdaptation", str9, new RuntimeException(str9));
                                    } else {
                                        double d9 = ly7Var.d;
                                        if (d9 <= 0.0d) {
                                            String str10 = "Invalid badNetwork.lostPacketsLimitForRttHighBound: " + d9 + " Must be >= 0";
                                            xwbVar.reportException("MediaAdaptation", str10, new RuntimeException(str10));
                                        } else {
                                            long j = ly7Var.e;
                                            if (j <= 0) {
                                                String strJ = us8.j(j, "Invalid badNetwork.recoveryTimeoutMs: ", " Must be >= 0");
                                                xwbVar.reportException("MediaAdaptation", strJ, new RuntimeException(strJ));
                                            } else {
                                                int i = ky7Var.f;
                                                if (i < 0) {
                                                    String str11 = "Invalid badNetwork.videoBitrateLevel1K : " + i + " Must be >= 0 (" + d + ")";
                                                    xwbVar.reportException("MediaAdaptation", str11, new RuntimeException(str11));
                                                } else {
                                                    int i2 = ky7Var.g;
                                                    if (i2 > i) {
                                                        String strG = rf0.g("Invalid badNetwork.videoBitrateLevel2K : ", i2, " Must be <= (", i, ")");
                                                        xwbVar.reportException("MediaAdaptation", strG, new RuntimeException(strG));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            my7Var2 = new my7();
        } else {
            my7Var2 = new my7();
        }
        this.i = my7Var2;
        this.k = 1;
        this.l = new CopyOnWriteArrayList();
        xwbVar.log("MediaAdaptation", "Media adaptation control enabled. Configuration is " + my7Var2);
        CopyOnWriteArrayList copyOnWriteArrayList = qqdVar.j;
        if (!copyOnWriteArrayList.contains(this)) {
            copyOnWriteArrayList.add(this);
        }
        int i3 = this.h + 1;
        this.h = i3;
        axbVar.logSimple(tqd.switches_to_good_net, ((dt3) ct3Var).a, String.valueOf(i3));
    }

    @Override // defpackage.mh9
    public final void a(iy7 iy7Var) {
        this.l.remove(iy7Var);
    }

    public final ema b(int i) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        gma gmaVar;
        ema emaVar;
        ema emaVar2 = this.j;
        if (emaVar2 == null) {
            i2 = 1280;
            i3 = 1280;
            str = "maintain-framerate";
            i4 = 1000;
            i5 = 30;
            gmaVar = null;
        } else {
            int i6 = emaVar2.a;
            int i7 = emaVar2.b;
            int i8 = emaVar2.c;
            int i9 = emaVar2.d;
            gma gmaVar2 = emaVar2.f;
            String str2 = emaVar2.e;
            str = str2 == null ? "maintain-framerate" : str2;
            i2 = i6;
            i3 = i7;
            i4 = i8;
            i5 = i9;
            gmaVar = gmaVar2;
        }
        int i10 = oy7.$EnumSwitchMapping$0[hr1.t(i)];
        my7 my7Var = this.i;
        if (i10 == 1) {
            ky7 ky7Var = my7Var.a;
            if (ky7Var.i) {
                i2 = 320;
            }
            emaVar = new ema(i2, i3, ky7Var.j ? ky7Var.g : i4, i5, str, gmaVar, 4, ky7Var.k ? 3 : 0, wn6.p(i));
        } else {
            if (i10 != 2) {
                ema emaVar3 = this.j;
                if (emaVar3 == null) {
                    return new ema(i2, i3, i4, i5, str, gmaVar, 1, 0, wn6.p(i));
                }
                return new ema(emaVar3.a, emaVar3.b, emaVar3.c, emaVar3.d, "maintain-framerate", emaVar3.f, 1, emaVar3.h, wn6.p(i));
            }
            ky7 ky7Var2 = my7Var.a;
            if (ky7Var2.i) {
                i2 = 640;
            }
            emaVar = new ema(i2, i3, ky7Var2.j ? ky7Var2.f : i4, i5, str, gmaVar, 2, ky7Var2.k ? 2 : 0, wn6.p(i));
        }
        return emaVar;
    }

    public final void c(int i, ny7 ny7Var) {
        this.d.log("MediaAdaptation", "Update network condition. Current condition is " + wn6.s(this.k) + ", new one is " + wn6.s(i) + ", state is " + ny7Var);
        int i2 = oy7.$EnumSwitchMapping$0[hr1.t(i)];
        tqd tqdVar = tqd.switches_to_bad_net;
        ct3 ct3Var = this.e;
        axb axbVar = this.b;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    int i3 = this.h + 1;
                    this.h = i3;
                    axbVar.logSimple(tqd.switches_to_good_net, ((dt3) ct3Var).a, String.valueOf(i3));
                }
            } else if (this.k == 1) {
                int i4 = this.g + 1;
                this.g = i4;
                axbVar.logSimple(tqdVar, ((dt3) ct3Var).a, String.valueOf(i4));
            }
        } else if (this.k == 1) {
            int i5 = this.g + 1;
            this.g = i5;
            axbVar.logSimple(tqdVar, ((dt3) ct3Var).a, String.valueOf(i5));
        }
        this.k = i;
        jy7 jy7Var = new jy7(i, b(i), i != 1 && this.i.a.h);
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((iy7) it.next()).q(jy7Var);
        }
    }

    public final void d(iy7 iy7Var) {
        this.l.add(iy7Var);
        int i = this.k;
        jy7 jy7Var = new jy7(i, b(i), this.k != 1 && this.i.a.h);
        this.d.log("MediaAdaptation", "Got new subscriber, trigger my state event: " + jy7Var);
        iy7Var.q(jy7Var);
    }

    public final void e(ema emaVar) {
        this.j = emaVar;
        int i = this.k;
        jy7 jy7Var = new jy7(i, b(i), i != 1 && this.i.a.h);
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ((iy7) it.next()).q(jy7Var);
        }
    }
}
