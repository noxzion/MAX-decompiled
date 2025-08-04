package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p79 implements d75, utc {
    public int i;
    public long j;
    public int k;
    public yze l;
    public int n;
    public int o;
    public int p;
    public h75 q;
    public n79[] r;
    public long[][] s;
    public int t;
    public long u;
    public int v;
    public int h = 0;
    public final guc f = new guc();
    public final ArrayList g = new ArrayList();
    public final yze d = new yze(16);
    public final ArrayDeque e = new ArrayDeque();
    public final yze a = new yze(kjd.l);
    public final yze b = new yze(4);
    public final yze c = new yze(3, false);
    public int m = -1;

    @Override // defpackage.utc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        this.e.clear();
        this.k = 0;
        this.m = -1;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        if (j == 0) {
            if (this.h != 3) {
                this.h = 0;
                this.k = 0;
                return;
            } else {
                guc gucVar = this.f;
                gucVar.a.clear();
                gucVar.b = 0;
                this.g.clear();
                return;
            }
        }
        n79[] n79VarArr = this.r;
        if (n79VarArr != null) {
            for (n79 n79Var : n79VarArr) {
                cpe cpeVar = n79Var.b;
                int iF = mze.f(cpeVar.f, j2, false);
                while (true) {
                    if (iF < 0) {
                        iF = -1;
                        break;
                    } else if ((cpeVar.g[iF] & 1) != 0) {
                        break;
                    } else {
                        iF--;
                    }
                }
                if (iF == -1) {
                    iF = cpeVar.a(j2);
                }
                n79Var.e = iF;
                fse fseVar = n79Var.d;
                if (fseVar != null) {
                    fseVar.b = false;
                    fseVar.c = 0;
                }
            }
        }
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        long j2;
        long j3;
        long jMin;
        long j4;
        boolean z;
        int[] iArr;
        long j5;
        int iA;
        p79 p79Var = this;
        long j6 = j;
        n79[] n79VarArr = p79Var.r;
        n79VarArr.getClass();
        int length = n79VarArr.length;
        ytc ytcVar = ytc.c;
        if (length == 0) {
            return new stc(ytcVar, ytcVar);
        }
        int i = p79Var.t;
        boolean z2 = false;
        if (i != -1) {
            cpe cpeVar = p79Var.r[i].b;
            int iF = mze.f(cpeVar.f, j6, false);
            while (true) {
                if (iF < 0) {
                    iF = -1;
                    break;
                }
                if ((cpeVar.g[iF] & 1) != 0) {
                    break;
                }
                iF--;
            }
            if (iF == -1) {
                iF = cpeVar.a(j6);
            }
            if (iF == -1) {
                return new stc(ytcVar, ytcVar);
            }
            long[] jArr = cpeVar.f;
            long j7 = jArr[iF];
            long[] jArr2 = cpeVar.c;
            j2 = jArr2[iF];
            if (j7 >= j6 || iF >= cpeVar.b - 1 || (iA = cpeVar.a(j6)) == -1 || iA == iF) {
                j5 = -9223372036854775807L;
                jMin = -1;
            } else {
                j5 = jArr[iA];
                jMin = jArr2[iA];
            }
            j3 = j5;
            j6 = j7;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
            jMin = -1;
        }
        int i2 = 0;
        long jMin2 = j2;
        while (true) {
            n79[] n79VarArr2 = p79Var.r;
            if (i2 >= n79VarArr2.length) {
                break;
            }
            if (i2 != p79Var.t) {
                cpe cpeVar2 = n79VarArr2[i2].b;
                int iF2 = mze.f(cpeVar2.f, j6, z2);
                while (true) {
                    iArr = cpeVar2.g;
                    if (iF2 < 0) {
                        iF2 = -1;
                        break;
                    }
                    if ((iArr[iF2] & 1) != 0) {
                        break;
                    }
                    iF2--;
                }
                if (iF2 == -1) {
                    iF2 = cpeVar2.a(j6);
                }
                long[] jArr3 = cpeVar2.c;
                if (iF2 == -1) {
                    j4 = j6;
                } else {
                    j4 = j6;
                    jMin2 = Math.min(jArr3[iF2], jMin2);
                }
                if (j3 != -9223372036854775807L) {
                    z = false;
                    int iF3 = mze.f(cpeVar2.f, j3, false);
                    while (true) {
                        if (iF3 < 0) {
                            iF3 = -1;
                            break;
                        }
                        if ((iArr[iF3] & 1) != 0) {
                            break;
                        }
                        iF3--;
                    }
                    if (iF3 == -1) {
                        iF3 = cpeVar2.a(j3);
                    }
                    if (iF3 != -1) {
                        jMin = Math.min(jArr3[iF3], jMin);
                    }
                } else {
                    z = false;
                }
            } else {
                j4 = j6;
                z = z2;
            }
            i2++;
            p79Var = this;
            z2 = z;
            j6 = j4;
        }
        ytc ytcVar2 = new ytc(j6, jMin2);
        return j3 == -9223372036854775807L ? new stc(ytcVar2, ytcVar2) : new stc(ytcVar2, new ytc(j3, jMin));
    }

    @Override // defpackage.utc
    public final long f() {
        return this.u;
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.q = h75Var;
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) {
        return pa2.K(f75Var, false, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0466, code lost:
    
        r3 = r10;
        r9 = r36.k;
        r10 = r36.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x046e, code lost:
    
        if (r9 != 0) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0477, code lost:
    
        if (r37.i(r10.a, 0, 8, r3) != false) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0479, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x047b, code lost:
    
        r36.k = 8;
        r10.H(0);
        r36.j = r10.w();
        r36.i = r10.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x048f, code lost:
    
        r13 = r36.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0495, code lost:
    
        if (r13 != 1) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0497, code lost:
    
        r37.readFully(r10.a, 8, 8);
        r36.k += 8;
        r36.j = r10.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x04ac, code lost:
    
        if (r13 != 0) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x04ae, code lost:
    
        r13 = r37.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x04b4, code lost:
    
        if (r13 != (-1)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x04b6, code lost:
    
        r9 = (defpackage.nx) r12.peek();
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x04bc, code lost:
    
        if (r9 == null) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x04be, code lost:
    
        r13 = r9.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x04c2, code lost:
    
        if (r13 == (-1)) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x04c4, code lost:
    
        r36.j = (r13 - r37.g()) + r36.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x04cf, code lost:
    
        r3 = r36.j;
        r9 = r36.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x04d6, code lost:
    
        if (r3 < r9) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x04d8, code lost:
    
        r3 = r36.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x04e3, code lost:
    
        if (r3 == 1836019574) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x04e8, code lost:
    
        if (r3 == 1953653099) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x04ed, code lost:
    
        if (r3 == 1835297121) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x04f2, code lost:
    
        if (r3 == 1835626086) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x04f7, code lost:
    
        if (r3 == 1937007212) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x04fc, code lost:
    
        if (r3 == 1701082227) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x04fe, code lost:
    
        if (r3 != 1835365473) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0506, code lost:
    
        if (r3 == 1835296868) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x050b, code lost:
    
        if (r3 == 1836476516) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x050d, code lost:
    
        if (r3 == 1751411826) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0512, code lost:
    
        if (r3 == 1937011556) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0517, code lost:
    
        if (r3 == 1937011827) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x051c, code lost:
    
        if (r3 == 1937011571) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0521, code lost:
    
        if (r3 == 1668576371) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0526, code lost:
    
        if (r3 == 1701606260) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x052b, code lost:
    
        if (r3 == 1937011555) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0530, code lost:
    
        if (r3 == 1937011578) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0535, code lost:
    
        if (r3 == 1937013298) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x053a, code lost:
    
        if (r3 == 1937007471) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x053f, code lost:
    
        if (r3 == 1668232756) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0544, code lost:
    
        if (r3 == 1953196132) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0549, code lost:
    
        if (r3 == 1718909296) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x054e, code lost:
    
        if (r3 == 1969517665) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0553, code lost:
    
        if (r3 == 1801812339) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0558, code lost:
    
        if (r3 != 1768715124) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x055b, code lost:
    
        r3 = r37.g();
        r9 = r36.k;
        r28 = r3 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0569, code lost:
    
        if (r36.i != 1836086884) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x056b, code lost:
    
        new defpackage.o69(0, r28, -9223372036854775807L, r28 + r9, r36.j - r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x057d, code lost:
    
        r36.l = null;
        r36.h = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0583, code lost:
    
        r3 = 0;
        r4 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0587, code lost:
    
        if (r9 != 8) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0589, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x058b, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x058c, code lost:
    
        defpackage.swb.h(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0596, code lost:
    
        if (r36.j > 2147483647L) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0598, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x059a, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x059b, code lost:
    
        defpackage.swb.h(r3);
        r3 = new defpackage.yze((int) r36.j);
        java.lang.System.arraycopy(r10.a, 0, r3.a, 0, 8);
        r36.l = r3;
        r36.h = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x05b4, code lost:
    
        r9 = r37.g();
        r11 = r36.j;
        r4 = r36.k;
        r9 = (r9 + r11) - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x05c2, code lost:
    
        if (r11 == r4) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x05c6, code lost:
    
        if (r36.i != 1835365473) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x05c8, code lost:
    
        r14.E(8);
        r37.m(0, r14.a, 8);
        r3 = defpackage.yx.a;
        r3 = r14.b;
        r4 = 4;
        r14.I(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x05e0, code lost:
    
        if (r14.h() == 1751411826) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x05e2, code lost:
    
        r3 = r3 + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x05e3, code lost:
    
        r14.H(r3);
        r37.z(r14.b);
        r37.y();
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x05ef, code lost:
    
        r4 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x05f0, code lost:
    
        r12.push(new defpackage.nx(r36.i, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0602, code lost:
    
        if (r36.j != r36.k) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0604, code lost:
    
        j(r9);
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0609, code lost:
    
        r3 = 0;
        r36.h = 0;
        r36.k = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x061a, code lost:
    
        throw com.google.android.exoplayer2.ParserException.c("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x045f  */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v20 */
    @Override // defpackage.d75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(defpackage.f75 r37, defpackage.le4 r38) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 1600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p79.i(f75, le4):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c1, code lost:
    
        if (r6 != 1936679791) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c3, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ce, code lost:
    
        if (r6 != 1920233063) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01d0, code lost:
    
        r1 = defpackage.xs7.K(r6, "ITUNESADVISORY", r11, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01dc, code lost:
    
        if (r6 != 1885823344) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01de, code lost:
    
        r1 = defpackage.xs7.K(r6, "ITUNESGAPLESS", r11, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01eb, code lost:
    
        if (r6 != 1936683886) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ed, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01f8, code lost:
    
        if (r6 != 1953919848) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01fa, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0205, code lost:
    
        if (r6 != 757935405) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0207, code lost:
    
        r1 = null;
        r9 = null;
        r6 = -1;
        r13 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x020b, code lost:
    
        r14 = r11.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x020d, code lost:
    
        if (r14 >= r12) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x020f, code lost:
    
        r20 = r11.h();
        r29 = r5;
        r5 = r11.h();
        r11.I(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x021f, code lost:
    
        if (r5 != 1835360622) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0221, code lost:
    
        r9 = r11.r(r20 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0232, code lost:
    
        if (r5 != 1851878757) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0234, code lost:
    
        r1 = r11.r(r20 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x023e, code lost:
    
        if (r5 != 1684108385) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0240, code lost:
    
        r6 = r14;
        r13 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0244, code lost:
    
        r11.I(r20 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0249, code lost:
    
        r5 = r29;
        r2 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x024d, code lost:
    
        r29 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x024f, code lost:
    
        if (r9 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0251, code lost:
    
        if (r1 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0254, code lost:
    
        if (r6 != (-1)) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0257, code lost:
    
        r11.H(r6);
        r11.I(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0269, code lost:
    
        r9 = new defpackage.pz6(r9, r1, r11.r(r13 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x026b, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x026c, code lost:
    
        r11.H(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0271, code lost:
    
        r29 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0275, code lost:
    
        r1 = r6 & 16777215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x027a, code lost:
    
        if (r1 != 6516084) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x027c, code lost:
    
        r1 = r11.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0287, code lost:
    
        if (r11.h() != 1684108385) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0289, code lost:
    
        r11.I(8);
        r1 = r11.r(r1 - 16);
        r9 = new defpackage.x33("und", r1, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x029d, code lost:
    
        r1 = java.lang.String.valueOf(defpackage.rx.d(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02a9, code lost:
    
        if (r1.length() == 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02ab, code lost:
    
        "Failed to parse comment attribute: ".concat(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02b4, code lost:
    
        if (r1 == 7233901) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02b9, code lost:
    
        if (r1 != 7631467) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02c0, code lost:
    
        if (r1 == 6516589) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02c5, code lost:
    
        if (r1 != 7828084) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02cc, code lost:
    
        if (r1 != 6578553) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02ce, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02d8, code lost:
    
        if (r1 != 4280916) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02da, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02e4, code lost:
    
        if (r1 != 7630703) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02e6, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02f1, code lost:
    
        if (r1 != 6384738) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02f3, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02fe, code lost:
    
        if (r1 != 7108978) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0300, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x030b, code lost:
    
        if (r1 != 6776174) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x030d, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0316, code lost:
    
        if (r1 != 6779504) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0318, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0320, code lost:
    
        r2 = java.lang.String.valueOf(defpackage.rx.d(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x032e, code lost:
    
        if (r2.length() == 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0330, code lost:
    
        "Skipped unknown metadata entry: ".concat(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0333, code lost:
    
        r11.H(r12);
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0338, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0340, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0348, code lost:
    
        if (r9 == null) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x034a, code lost:
    
        r4.add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x034d, code lost:
    
        r5 = r29;
        r2 = 4;
        r14 = 1684108385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x035c, code lost:
    
        r11.H(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x035f, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0364, code lost:
    
        if (r4.isEmpty() == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0366, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0368, code lost:
    
        r9 = new defpackage.y29(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x036d, code lost:
    
        r20 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        r11.H(r5);
        r5 = r5 + r6;
        r11.I(r13);
        r4 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
    
        r6 = r11.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
    
        if (r6 >= r5) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        r12 = r11.h() + r6;
        r6 = r11.h();
        r9 = (r6 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b8, code lost:
    
        if (r9 == 169) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bc, code lost:
    
        if (r9 != 253) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        r29 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c5, code lost:
    
        if (r6 != 1735291493) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c7, code lost:
    
        r11.I(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ce, code lost:
    
        if (r11.h() != r14) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        r11.I(8);
        r1 = r11.v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00da, code lost:
    
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00db, code lost:
    
        if (r1 <= 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
    
        if (r1 > 192) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e1, code lost:
    
        r1 = defpackage.xs7.w[r1 - 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e8, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e9, code lost:
    
        if (r1 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00eb, code lost:
    
        r6 = new defpackage.nfe("TCON", null, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f2, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f3, code lost:
    
        r11.H(r12);
        r29 = r5;
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fe, code lost:
    
        if (r6 != 1684632427) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0100, code lost:
    
        r9 = defpackage.xs7.I(r6, r11, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0106, code lost:
    
        r11.H(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0109, code lost:
    
        r29 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0113, code lost:
    
        if (r6 != 1953655662) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0115, code lost:
    
        r9 = defpackage.xs7.I(r6, r11, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011f, code lost:
    
        if (r6 != 1953329263) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0121, code lost:
    
        r1 = defpackage.xs7.K(r6, "TBPM", r11, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0129, code lost:
    
        r11.H(r12);
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0131, code lost:
    
        if (r6 != 1668311404) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0133, code lost:
    
        r1 = defpackage.xs7.K(r6, "TCMP", r11, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013e, code lost:
    
        if (r6 != 1668249202) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0140, code lost:
    
        r1 = r11.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0148, code lost:
    
        if (r11.h() != r14) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x014a, code lost:
    
        r6 = r11.h() & 16777215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0152, code lost:
    
        if (r6 != 13) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0154, code lost:
    
        r9 = "image/jpeg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0159, code lost:
    
        if (r6 != 14) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015b, code lost:
    
        r9 = "image/png";
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015e, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015f, code lost:
    
        if (r9 != null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0161, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0164, code lost:
    
        r11.I(r2);
        r1 = r1 - 16;
        r6 = new byte[r1];
        r11.g(0, r6, r1);
        r9 = new defpackage.tl(r9, null, 3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0179, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0180, code lost:
    
        if (r6 != 1631670868) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0182, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x018d, code lost:
    
        if (r6 != 1936682605) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x018f, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x019a, code lost:
    
        if (r6 != 1936679276) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x019c, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a7, code lost:
    
        if (r6 != 1936679282) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01a9, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b4, code lost:
    
        if (r6 != 1936679265) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b6, code lost:
    
        r9 = defpackage.xs7.J(r6, r11, "TSOP");
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05f2 A[PHI: r1
  0x05f2: PHI (r1v22 y29) = (r1v10 y29), (r1v10 y29), (r1v16 y29), (r1v10 y29) binds: [B:300:0x05f6, B:301:0x05f8, B:402:0x05f2, B:296:0x05ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x06bc A[LOOP:12: B:338:0x06b9->B:340:0x06bc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0660 A[EDGE_INSN: B:401:0x0660->B:325:0x0660 BREAK  A[LOOP:10: B:314:0x062a->B:324:0x065a], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(long r31) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 1875
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p79.j(long):void");
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
