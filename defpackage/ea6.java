package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.camera2.CameraCaptureSession;
import android.util.Log;
import android.util.Rational;
import android.util.SparseArray;
import android.view.View;
import androidx.media3.common.ParserException;
import androidx.media3.exoplayer.dash.DashManifestStaleException;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Provider;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.emoji.font.LoadEmojiFontWorker;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class ea6 implements pu, ywb, af1, i36, j7f, vv1, lj7, of3, Provider, i39, a3b, vy3, god {
    public static volatile ea6 c;
    public static final int[] o = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ ea6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static String F(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    @Override // defpackage.vy3
    public boolean A() {
        return true;
    }

    public void B(int i, int i2, r74 r74Var) throws ParserException, EOFException, InterruptedIOException {
        int i3;
        long j;
        int i4;
        int i5;
        int i6;
        yw7 yw7Var = (yw7) this.b;
        SparseArray sparseArray = yw7Var.c;
        int i7 = 4;
        int i8 = 0;
        int i9 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (yw7Var.X0 != 2) {
                    return;
                }
                ww7 ww7Var = (ww7) sparseArray.get(yw7Var.d1);
                if (yw7Var.g1 != 4 || !"V_VP9".equals(ww7Var.b)) {
                    r74Var.z(i2);
                    return;
                }
                ija ijaVar = yw7Var.E0;
                ijaVar.D(i2);
                r74Var.i(ijaVar.a, 0, i2, false);
                return;
            }
            if (i == 16877) {
                yw7Var.b(i);
                ww7 ww7Var2 = yw7Var.L0;
                int i10 = ww7Var2.g;
                if (i10 != 1685485123 && i10 != 1685480259) {
                    r74Var.z(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                ww7Var2.O = bArr;
                r74Var.i(bArr, 0, i2, false);
                return;
            }
            if (i == 16981) {
                yw7Var.b(i);
                ww7 ww7Var3 = yw7Var.L0;
                byte[] bArr2 = new byte[i2];
                ww7Var3.i = bArr2;
                r74Var.i(bArr2, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr3 = new byte[i2];
                r74Var.i(bArr3, 0, i2, false);
                yw7Var.b(i);
                yw7Var.L0.j = new zoe(1, 0, 0, bArr3);
                return;
            }
            if (i == 21419) {
                ija ijaVar2 = yw7Var.z0;
                Arrays.fill(ijaVar2.a, (byte) 0);
                r74Var.i(ijaVar2.a, 4 - i2, i2, false);
                ijaVar2.G(0);
                yw7Var.N0 = (int) ijaVar2.w();
                return;
            }
            if (i == 25506) {
                yw7Var.b(i);
                ww7 ww7Var4 = yw7Var.L0;
                byte[] bArr4 = new byte[i2];
                ww7Var4.k = bArr4;
                r74Var.i(bArr4, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw ParserException.a(null, "Unexpected id: " + i);
            }
            yw7Var.b(i);
            ww7 ww7Var5 = yw7Var.L0;
            byte[] bArr5 = new byte[i2];
            ww7Var5.w = bArr5;
            r74Var.i(bArr5, 0, i2, false);
            return;
        }
        int i11 = yw7Var.X0;
        ija ijaVar3 = yw7Var.x0;
        if (i11 == 0) {
            yze yzeVar = yw7Var.b;
            yw7Var.d1 = (int) yzeVar.C(r74Var, false, true, 8);
            yw7Var.e1 = yzeVar.c;
            yw7Var.Z0 = -9223372036854775807L;
            yw7Var.X0 = 1;
            ijaVar3.D(0);
        }
        ww7 ww7Var6 = (ww7) sparseArray.get(yw7Var.d1);
        if (ww7Var6 == null) {
            r74Var.z(i2 - yw7Var.e1);
            yw7Var.X0 = 0;
            return;
        }
        ww7Var6.Y.getClass();
        if (yw7Var.X0 == 1) {
            yw7Var.f(r74Var, 3);
            int i12 = (ijaVar3.a[2] & 6) >> 1;
            if (i12 == 0) {
                yw7Var.b1 = 1;
                int[] iArr = yw7Var.c1;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                yw7Var.c1 = iArr;
                iArr[0] = (i2 - yw7Var.e1) - 3;
            } else {
                yw7Var.f(r74Var, 4);
                int i13 = (ijaVar3.a[3] & 255) + 1;
                yw7Var.b1 = i13;
                int[] iArr2 = yw7Var.c1;
                if (iArr2 == null) {
                    iArr2 = new int[i13];
                } else if (iArr2.length < i13) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i13)];
                }
                yw7Var.c1 = iArr2;
                if (i12 == 2) {
                    int i14 = (i2 - yw7Var.e1) - 4;
                    int i15 = yw7Var.b1;
                    Arrays.fill(iArr2, 0, i15, i14 / i15);
                } else {
                    if (i12 != 1) {
                        if (i12 != 3) {
                            throw ParserException.a(null, "Unexpected lacing value: " + i12);
                        }
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            int i18 = yw7Var.b1 - i9;
                            if (i16 >= i18) {
                                yw7Var.c1[i18] = ((i2 - yw7Var.e1) - i7) - i17;
                                break;
                            }
                            yw7Var.c1[i16] = i8;
                            int i19 = i7 + 1;
                            yw7Var.f(r74Var, i19);
                            if (ijaVar3.a[i7] == 0) {
                                throw ParserException.a(null, "No valid varint length mask found");
                            }
                            int i20 = i8;
                            int i21 = 8;
                            while (true) {
                                if (i20 >= i21) {
                                    j = 0;
                                    i7 = i19;
                                    break;
                                }
                                int i22 = i9 << (7 - i20);
                                if ((ijaVar3.a[i7] & i22) != 0) {
                                    int i23 = i19 + i20;
                                    yw7Var.f(r74Var, i23);
                                    j = ijaVar3.a[i7] & 255 & (~i22);
                                    while (i19 < i23) {
                                        j = (j << 8) | (ijaVar3.a[i19] & 255);
                                        i19++;
                                        i23 = i23;
                                    }
                                    int i24 = i23;
                                    if (i16 > 0) {
                                        j -= (1 << ((i20 * 7) + 6)) - 1;
                                    }
                                    i7 = i24;
                                } else {
                                    i20++;
                                    i21 = 8;
                                    i9 = 1;
                                }
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                break;
                            }
                            int i25 = (int) j;
                            int[] iArr3 = yw7Var.c1;
                            if (i16 != 0) {
                                i25 += iArr3[i16 - 1];
                            }
                            iArr3[i16] = i25;
                            i17 += i25;
                            i16++;
                            i8 = 0;
                            i9 = 1;
                        }
                        throw ParserException.a(null, "EBML lacing sample size out of range.");
                    }
                    int i26 = 0;
                    int i27 = 0;
                    while (true) {
                        i4 = yw7Var.b1 - 1;
                        if (i26 >= i4) {
                            break;
                        }
                        yw7Var.c1[i26] = 0;
                        while (true) {
                            i5 = i7 + 1;
                            yw7Var.f(r74Var, i5);
                            int i28 = ijaVar3.a[i7] & 255;
                            int[] iArr4 = yw7Var.c1;
                            i6 = iArr4[i26] + i28;
                            iArr4[i26] = i6;
                            if (i28 != 255) {
                                break;
                            } else {
                                i7 = i5;
                            }
                        }
                        i27 += i6;
                        i26++;
                        i7 = i5;
                    }
                    yw7Var.c1[i4] = ((i2 - yw7Var.e1) - i7) - i27;
                }
            }
            byte[] bArr6 = ijaVar3.a;
            yw7Var.Y0 = yw7Var.i((bArr6[1] & 255) | (bArr6[0] << 8)) + yw7Var.S0;
            yw7Var.f1 = (ww7Var6.d == 2 || (i == 163 && (ijaVar3.a[2] & 128) == 128)) ? 1 : 0;
            yw7Var.X0 = 2;
            yw7Var.a1 = 0;
            i3 = 163;
        } else {
            i3 = 163;
        }
        if (i == i3) {
            while (true) {
                int i29 = yw7Var.a1;
                if (i29 >= yw7Var.b1) {
                    yw7Var.X0 = 0;
                    return;
                } else {
                    yw7Var.c(ww7Var6, yw7Var.Y0 + ((yw7Var.a1 * ww7Var6.e) / 1000), yw7Var.f1, yw7Var.j(r74Var, ww7Var6, yw7Var.c1[i29], false), 0);
                    yw7Var.a1++;
                }
            }
        } else {
            while (true) {
                int i30 = yw7Var.a1;
                if (i30 >= yw7Var.b1) {
                    return;
                }
                int[] iArr5 = yw7Var.c1;
                iArr5[i30] = yw7Var.j(r74Var, ww7Var6, iArr5[i30], true);
                yw7Var.a1++;
            }
        }
    }

    @Override // defpackage.vy3
    public long C() {
        return 0L;
    }

    @Override // defpackage.vy3
    public long D(long j) {
        return 1L;
    }

    @Override // defpackage.vy3
    public long E(long j, long j2) {
        return 1L;
    }

    public void G(a9 a9Var) {
        int i = a9Var.a;
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (i == 1) {
            recyclerView.F0.d0(a9Var.b, a9Var.d);
            return;
        }
        if (i == 2) {
            recyclerView.F0.g0(a9Var.b, a9Var.d);
        } else if (i == 4) {
            recyclerView.F0.i0(recyclerView, a9Var.b, a9Var.d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.F0.f0(a9Var.b, a9Var.d);
        }
    }

    public b7c H(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int iD = recyclerView.x0.D();
        int i2 = 0;
        b7c b7cVar = null;
        while (true) {
            if (i2 >= iD) {
                break;
            }
            b7c b7cVarU = RecyclerView.U(recyclerView.x0.C(i2));
            if (b7cVarU != null && !b7cVarU.p() && b7cVarU.c == i) {
                if (!recyclerView.x0.H(b7cVarU.a)) {
                    b7cVar = b7cVarU;
                    break;
                }
                b7cVar = b7cVarU;
            }
            i2++;
        }
        if (b7cVar == null) {
            return null;
        }
        if (!recyclerView.x0.H(b7cVar.a)) {
            return b7cVar;
        }
        boolean z = RecyclerView.P1;
        return null;
    }

    public void I(int i, long j) throws ParserException {
        yw7 yw7Var = (yw7) this.b;
        yw7Var.getClass();
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw ParserException.a(null, "ContentEncodingOrder " + j + " not supported");
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw ParserException.a(null, "ContentEncodingScope " + j + " not supported");
        }
        switch (i) {
            case 131:
                yw7Var.b(i);
                yw7Var.L0.d = (int) j;
                return;
            case 136:
                yw7Var.b(i);
                yw7Var.L0.W = j == 1;
                return;
            case 155:
                yw7Var.Z0 = yw7Var.i(j);
                return;
            case 159:
                yw7Var.b(i);
                yw7Var.L0.P = (int) j;
                return;
            case 176:
                yw7Var.b(i);
                yw7Var.L0.m = (int) j;
                return;
            case 179:
                yw7Var.a(i);
                yw7Var.T0.a(yw7Var.i(j));
                return;
            case 186:
                yw7Var.b(i);
                yw7Var.L0.n = (int) j;
                return;
            case 215:
                yw7Var.b(i);
                yw7Var.L0.c = (int) j;
                return;
            case 231:
                yw7Var.S0 = yw7Var.i(j);
                return;
            case 238:
                yw7Var.g1 = (int) j;
                return;
            case 241:
                if (yw7Var.V0) {
                    return;
                }
                yw7Var.a(i);
                yw7Var.U0.a(j);
                yw7Var.V0 = true;
                return;
            case 251:
                yw7Var.h1 = true;
                return;
            case 16871:
                yw7Var.b(i);
                yw7Var.L0.g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw ParserException.a(null, "ContentCompAlgo " + j + " not supported");
            case 17029:
                if (j < 1 || j > 2) {
                    throw ParserException.a(null, "DocTypeReadVersion " + j + " not supported");
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw ParserException.a(null, "EBMLReadVersion " + j + " not supported");
            case 18401:
                if (j == 5) {
                    return;
                }
                throw ParserException.a(null, "ContentEncAlgo " + j + " not supported");
            case 18408:
                if (j == 1) {
                    return;
                }
                throw ParserException.a(null, "AESSettingsCipherMode " + j + " not supported");
            case 21420:
                yw7Var.O0 = j + yw7Var.H0;
                return;
            case 21432:
                int i2 = (int) j;
                yw7Var.b(i);
                if (i2 == 0) {
                    yw7Var.L0.x = 0;
                    return;
                }
                if (i2 == 1) {
                    yw7Var.L0.x = 2;
                    return;
                } else if (i2 == 3) {
                    yw7Var.L0.x = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    yw7Var.L0.x = 3;
                    return;
                }
            case 21680:
                yw7Var.b(i);
                yw7Var.L0.p = (int) j;
                return;
            case 21682:
                yw7Var.b(i);
                yw7Var.L0.r = (int) j;
                return;
            case 21690:
                yw7Var.b(i);
                yw7Var.L0.q = (int) j;
                return;
            case 21930:
                yw7Var.b(i);
                yw7Var.L0.V = j == 1;
                return;
            case 21938:
                yw7Var.b(i);
                ww7 ww7Var = yw7Var.L0;
                ww7Var.y = true;
                ww7Var.o = (int) j;
                return;
            case 21998:
                yw7Var.b(i);
                yw7Var.L0.f = (int) j;
                return;
            case 22186:
                yw7Var.b(i);
                yw7Var.L0.S = j;
                return;
            case 22203:
                yw7Var.b(i);
                yw7Var.L0.T = j;
                return;
            case 25188:
                yw7Var.b(i);
                yw7Var.L0.Q = (int) j;
                return;
            case 30114:
                yw7Var.i1 = j;
                return;
            case 30321:
                yw7Var.b(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    yw7Var.L0.s = 0;
                    return;
                }
                if (i3 == 1) {
                    yw7Var.L0.s = 1;
                    return;
                } else if (i3 == 2) {
                    yw7Var.L0.s = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    yw7Var.L0.s = 3;
                    return;
                }
            case 2352003:
                yw7Var.b(i);
                yw7Var.L0.e = (int) j;
                return;
            case 2807729:
                yw7Var.I0 = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        yw7Var.b(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            yw7Var.L0.B = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            yw7Var.L0.B = 1;
                            return;
                        }
                    case 21946:
                        yw7Var.b(i);
                        int i5 = z23.i((int) j);
                        if (i5 != -1) {
                            yw7Var.L0.A = i5;
                            return;
                        }
                        return;
                    case 21947:
                        yw7Var.b(i);
                        yw7Var.L0.y = true;
                        int iH = z23.h((int) j);
                        if (iH != -1) {
                            yw7Var.L0.z = iH;
                            return;
                        }
                        return;
                    case 21948:
                        yw7Var.b(i);
                        yw7Var.L0.C = (int) j;
                        return;
                    case 21949:
                        yw7Var.b(i);
                        yw7Var.L0.D = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // defpackage.pu
    public jue J(long j, List list) {
        boolean zIsEmpty = list.isEmpty();
        jue jueVar = jue.a;
        if (zIsEmpty) {
            return jueVar;
        }
        ((fw) this.b).B();
        ((fw) this.b).o(j, list, true, false);
        return jueVar;
    }

    public void K(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int iD = recyclerView.x0.D();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iD; i6++) {
            View viewC = recyclerView.x0.C(i6);
            b7c b7cVarU = RecyclerView.U(viewC);
            if (b7cVarU != null && !b7cVarU.w() && (i4 = b7cVarU.c) >= i && i4 < i5) {
                b7cVarU.f(2);
                if (obj == null) {
                    b7cVarU.f(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
                } else if ((1024 & b7cVarU.y0) == 0) {
                    if (b7cVarU.z0 == null) {
                        ArrayList arrayList = new ArrayList();
                        b7cVarU.z0 = arrayList;
                        b7cVarU.A0 = Collections.unmodifiableList(arrayList);
                    }
                    b7cVarU.z0.add(obj);
                }
                ((n6c) viewC.getLayoutParams()).c = true;
            }
        }
        t6c t6cVar = recyclerView.c;
        for (int size = t6cVar.c.size() - 1; size >= 0; size--) {
            b7c b7cVar = (b7c) t6cVar.c.get(size);
            if (b7cVar != null && (i3 = b7cVar.c) >= i && i3 < i5) {
                b7cVar.f(2);
                t6cVar.f(size);
            }
        }
        recyclerView.A1 = true;
    }

    public void L(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int iD = recyclerView.x0.D();
        for (int i3 = 0; i3 < iD; i3++) {
            b7c b7cVarU = RecyclerView.U(recyclerView.x0.C(i3));
            if (b7cVarU != null && !b7cVarU.w() && b7cVarU.c >= i) {
                if (RecyclerView.Q1) {
                    b7cVarU.toString();
                }
                b7cVarU.t(i2, false);
                recyclerView.w1.g = true;
            }
        }
        t6c t6cVar = recyclerView.c;
        int size = t6cVar.c.size();
        for (int i4 = 0; i4 < size; i4++) {
            b7c b7cVar = (b7c) t6cVar.c.get(i4);
            if (b7cVar != null && b7cVar.c >= i) {
                if (RecyclerView.Q1) {
                    b7cVar.toString();
                }
                b7cVar.t(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.z1 = true;
    }

    public void M(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int iD = recyclerView.x0.D();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iD; i11++) {
            b7c b7cVarU = RecyclerView.U(recyclerView.x0.C(i11));
            if (b7cVarU != null && (i9 = b7cVarU.c) >= i4 && i9 <= i3) {
                if (RecyclerView.Q1) {
                    b7cVarU.toString();
                }
                if (b7cVarU.c == i) {
                    b7cVarU.t(i2 - i, false);
                } else {
                    b7cVarU.t(i5, false);
                }
                recyclerView.w1.g = true;
            }
        }
        t6c t6cVar = recyclerView.c;
        t6cVar.getClass();
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = t6cVar.c.size();
        for (int i12 = 0; i12 < size; i12++) {
            b7c b7cVar = (b7c) t6cVar.c.get(i12);
            if (b7cVar != null && (i8 = b7cVar.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    b7cVar.t(i2 - i, false);
                } else {
                    b7cVar.t(i10, false);
                }
                if (RecyclerView.Q1) {
                    b7cVar.toString();
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.z1 = true;
    }

    public void N() {
        udd.s(LoadEmojiFontWorker.TAG, "onDownloadEmojiFontFailed", null);
        ((LoadEmojiFontWorker) this.b).state = new ri7();
    }

    public void O(mb8 mb8Var, ta8 ta8Var, ArrayList arrayList) {
        ub8 ub8Var = (ub8) this.b;
        if (mb8Var != ub8Var.u || ta8Var == null) {
            if (mb8Var == ub8Var.s) {
                if (ta8Var != null) {
                    ub8Var.m(ub8Var.r, ta8Var);
                }
                ub8Var.r.n(arrayList);
                return;
            }
            return;
        }
        wb8 wb8Var = ub8Var.t.a;
        String strC = ta8Var.c();
        xb8 xb8Var = new xb8(wb8Var, strC, ub8Var.b(wb8Var, strC));
        xb8Var.i(ta8Var);
        if (ub8Var.r == xb8Var) {
            return;
        }
        mb8 mb8Var2 = ub8Var.u;
        xb8 xb8Var2 = ub8Var.t;
        vb8 vb8Var = ub8Var.z;
        if (vb8Var != null) {
            if (!vb8Var.i && !vb8Var.j) {
                vb8Var.j = true;
                nb8 nb8Var = vb8Var.a;
                if (nb8Var != null) {
                    nb8Var.h(0);
                    nb8Var.d();
                }
            }
            ub8Var.z = null;
        }
        vb8 vb8Var2 = new vb8(ub8Var, xb8Var, mb8Var2, 3, xb8Var2, arrayList);
        ub8Var.z = vb8Var2;
        vb8Var2.a();
        ub8Var.t = null;
        ub8Var.u = null;
    }

    public y29 P(q74 q74Var, so6 so6Var) throws EOFException, InterruptedIOException {
        yze yzeVar = (yze) this.b;
        y29 y29VarV = null;
        int i = 0;
        while (true) {
            try {
                q74Var.r(yzeVar.a, 0, 10, false);
                yzeVar.H(0);
                if (yzeVar.x() != 4801587) {
                    break;
                }
                yzeVar.I(3);
                int iU = yzeVar.u();
                int i2 = iU + 10;
                if (y29VarV == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(yzeVar.a, 0, bArr, 0, 10);
                    q74Var.r(bArr, 10, iU, false);
                    y29VarV = new vo6(so6Var).V(i2, bArr);
                } else {
                    q74Var.b(iU, false);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        q74Var.Y = 0;
        q74Var.b(i, false);
        return y29VarV;
    }

    public void Q(int i, long j, long j2) throws ParserException {
        yw7 yw7Var = (yw7) this.b;
        oyb.l(yw7Var.s1);
        if (i == 160) {
            yw7Var.h1 = false;
            yw7Var.i1 = 0L;
            return;
        }
        if (i != 174) {
            if (i == 187) {
                yw7Var.V0 = false;
                return;
            }
            if (i == 19899) {
                yw7Var.N0 = -1;
                yw7Var.O0 = -1L;
                return;
            }
            if (i == 20533) {
                yw7Var.b(i);
                yw7Var.L0.h = true;
                return;
            }
            if (i == 21968) {
                yw7Var.b(i);
                yw7Var.L0.y = true;
                return;
            }
            if (i == 408125543) {
                long j3 = yw7Var.H0;
                if (j3 != -1 && j3 != j) {
                    throw ParserException.a(null, "Multiple Segment elements not supported");
                }
                yw7Var.H0 = j;
                yw7Var.G0 = j2;
                return;
            }
            if (i == 475249515) {
                yw7Var.T0 = new lq7(1);
                yw7Var.U0 = new lq7(1);
                return;
            } else {
                if (i == 524531317 && !yw7Var.M0) {
                    if (yw7Var.o && yw7Var.Q0 != -1) {
                        yw7Var.P0 = true;
                        return;
                    } else {
                        yw7Var.s1.M(new wc0(yw7Var.K0));
                        yw7Var.M0 = true;
                        return;
                    }
                }
                return;
            }
        }
        ww7 ww7Var = new ww7();
        ww7Var.m = -1;
        ww7Var.n = -1;
        ww7Var.o = -1;
        ww7Var.p = -1;
        ww7Var.q = -1;
        ww7Var.r = 0;
        ww7Var.s = -1;
        ww7Var.t = 0.0f;
        ww7Var.u = 0.0f;
        ww7Var.v = 0.0f;
        ww7Var.w = null;
        ww7Var.x = -1;
        ww7Var.y = false;
        ww7Var.z = -1;
        ww7Var.A = -1;
        ww7Var.B = -1;
        ww7Var.C = 1000;
        ww7Var.D = 200;
        ww7Var.E = -1.0f;
        ww7Var.F = -1.0f;
        ww7Var.G = -1.0f;
        ww7Var.H = -1.0f;
        ww7Var.I = -1.0f;
        ww7Var.J = -1.0f;
        ww7Var.K = -1.0f;
        ww7Var.L = -1.0f;
        ww7Var.M = -1.0f;
        ww7Var.N = -1.0f;
        ww7Var.P = 1;
        ww7Var.Q = -1;
        ww7Var.R = 8000;
        ww7Var.S = 0L;
        ww7Var.T = 0L;
        ww7Var.W = true;
        ww7Var.X = "eng";
        yw7Var.L0 = ww7Var;
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 7:
                return;
            default:
                bx6 bx6Var = (bx6) obj;
                xx4 xx4Var = (xx4) this.b;
                xx4Var.q.getClass();
                long jM = xhd.m();
                if (bx6Var.f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                e07.k(jM >= 0);
                bx6Var.g = jM;
                if (bx6Var.f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                bx6Var.h = true;
                bx6Var.b();
                ct0.a(ct0.A(bx6Var.d), new mv4(13, this), xx4Var.h);
                return;
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                Objects.requireNonNull(obj, "value is null");
                ((of3) this.b).accept(new um9(obj));
                break;
            default:
                udd.s(((r0d) this.b).X, "Error while runAfterDelay", (Throwable) obj);
                break;
        }
    }

    @Override // defpackage.vy3
    public long b(long j) {
        return 0L;
    }

    @Override // defpackage.lj7
    public void c() throws DashManifestStaleException {
        uy3 uy3Var = (uy3) this.b;
        uy3Var.A.c();
        DashManifestStaleException dashManifestStaleException = uy3Var.C;
        if (dashManifestStaleException != null) {
            throw dashManifestStaleException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a3b
    public void d(y4e y4eVar) {
        c5e c5eVar;
        if (!gt0.C()) {
            kq3.a(((k3b) this.b).getContext()).execute(new hg9(this, 17, y4eVar));
            return;
        }
        hu1 hu1Var = y4eVar.e;
        ((k3b) this.b).C0 = hu1Var.p();
        l3b l3bVar = ((k3b) this.b).A0;
        Rect rectE = hu1Var.g().e();
        l3bVar.getClass();
        l3bVar.a = new Rational(rectE.width(), rectE.height());
        synchronized (l3bVar) {
            l3bVar.c = rectE;
        }
        y4eVar.c(kq3.a(((k3b) this.b).getContext()), new xz(this, hu1Var, y4eVar, 24));
        k3b k3bVar = (k3b) this.b;
        io9 io9Var = k3bVar.b;
        h3b h3bVar = k3bVar.a;
        if (!(io9Var instanceof c5e) || k3b.c(y4eVar, h3bVar)) {
            k3b k3bVar2 = (k3b) this.b;
            if (k3b.c(y4eVar, k3bVar2.a)) {
                k3b k3bVar3 = (k3b) this.b;
                jhe jheVar = new jhe(k3bVar3, k3bVar3.o);
                jheVar.i = false;
                jheVar.k = new AtomicReference();
                c5eVar = jheVar;
            } else {
                k3b k3bVar4 = (k3b) this.b;
                c5eVar = new c5e(k3bVar4, k3bVar4.o);
            }
            k3bVar2.b = c5eVar;
        }
        fu1 fu1VarP = hu1Var.p();
        k3b k3bVar5 = (k3b) this.b;
        e3b e3bVar = new e3b(fu1VarP, k3bVar5.x0, k3bVar5.b);
        ((k3b) this.b).y0.set(e3bVar);
        hu1Var.f().g(kq3.a(((k3b) this.b).getContext()), e3bVar);
        ((k3b) this.b).b.l(y4eVar, new xz(this, e3bVar, hu1Var, 25));
        k3b k3bVar6 = (k3b) this.b;
        if (k3bVar6.indexOfChild(k3bVar6.c) == -1) {
            k3b k3bVar7 = (k3b) this.b;
            k3bVar7.addView(k3bVar7.c);
        }
        ((k3b) this.b).getClass();
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        switch (this.a) {
            case 7:
                synchronized (((ww1) this.b).a) {
                    try {
                        ((ww1) this.b).d.p();
                        int iT = hr1.t(((ww1) this.b).i);
                        if ((iT == 3 || iT == 5 || iT == 6) && !(th instanceof CancellationException)) {
                            ww1 ww1Var = (ww1) this.b;
                            int i = ww1Var.i;
                            ww1Var.d();
                        }
                    } finally {
                    }
                }
                return;
            default:
                ((xx4) this.b).b(0, "Unable to acquire InputBuffer.", th);
                return;
        }
    }

    @Override // defpackage.j7f
    public void f() {
        ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) this.b;
        if (ChatMediaViewerScreen.t0(chatMediaViewerScreen)) {
            chatMediaViewerScreen.C0(true);
            sf8 sf8Var = chatMediaViewerScreen.E0;
            if (sf8Var != null) {
                sf8Var.b(5);
            }
        }
    }

    @Override // defpackage.i39
    public long g() {
        return ((ByteBuffer) this.b).position();
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.b;
    }

    @Override // defpackage.j7f
    public void h() {
        sf8 sf8Var;
        ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) this.b;
        View view = chatMediaViewerScreen.getView();
        if (view != null) {
            view.setKeepScreenOn(false);
        }
        if (!ChatMediaViewerScreen.t0(chatMediaViewerScreen) || (sf8Var = chatMediaViewerScreen.E0) == null) {
            return;
        }
        sf8Var.b(2);
    }

    @Override // defpackage.j7f
    public void i() {
        sf8 sf8Var;
        ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) this.b;
        View view = chatMediaViewerScreen.getView();
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        if (chatMediaViewerScreen.z0().a() && ChatMediaViewerScreen.t0(chatMediaViewerScreen) && (sf8Var = chatMediaViewerScreen.E0) != null) {
            sf8Var.b(3);
        }
    }

    @Override // defpackage.vy3
    public long j(long j, long j2) {
        return j2;
    }

    @Override // defpackage.i39
    public int k() {
        return ((ByteBuffer) this.b).getInt();
    }

    @Override // defpackage.vy3
    public long l(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.i39
    public void m(int i) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // defpackage.vy3
    public long n(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // defpackage.j7f
    public void o() {
        sf8 sf8Var;
        ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) this.b;
        View view = chatMediaViewerScreen.getView();
        if (view != null) {
            view.setKeepScreenOn(false);
        }
        if (!ChatMediaViewerScreen.t0(chatMediaViewerScreen) || (sf8Var = chatMediaViewerScreen.E0) == null) {
            return;
        }
        sf8Var.b(2);
    }

    @Override // defpackage.vy3
    public mxb p(long j) {
        return (mxb) this.b;
    }

    @Override // defpackage.af1
    public PointF q() {
        PointF pointFQ;
        cf1 cf1Var = (cf1) this.b;
        af1 applicationPipDepended = cf1Var.getApplicationPipDepended();
        return (applicationPipDepended == null || (pointFQ = applicationPipDepended.q()) == null) ? kjd.y(cf1Var.getContext()) : pointFQ;
    }

    @Override // defpackage.vv1
    public void r(Typeface typeface) {
        j23 j23Var = (j23) this.b;
        if (j23Var.m(typeface)) {
            j23Var.i(false);
        }
    }

    @Override // defpackage.i39
    public int readUnsignedShort() {
        return ((ByteBuffer) this.b).getShort() & 65535;
    }

    @Override // defpackage.i39
    public long s() {
        return ((ByteBuffer) this.b).getInt() & 4294967295L;
    }

    @Override // defpackage.ywb
    public boolean shouldHideSensitiveInformation() {
        ((q0a) ((t97) this.b).getValue()).getClass();
        return true;
    }

    @Override // defpackage.j7f
    public void u() {
        sf8 sf8Var;
        ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) this.b;
        View view = chatMediaViewerScreen.getView();
        if (view != null) {
            view.setKeepScreenOn(false);
        }
        if (!ChatMediaViewerScreen.t0(chatMediaViewerScreen) || (sf8Var = chatMediaViewerScreen.E0) == null) {
            return;
        }
        sf8Var.b(2);
    }

    @Override // defpackage.vy3
    public long v(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.god
    public fod w() {
        return (om3) this.b;
    }

    @Override // defpackage.af1
    public void x(float f, float f2) {
        cf1 cf1Var = (cf1) this.b;
        af1 applicationPipDepended = cf1Var.getApplicationPipDepended();
        if (applicationPipDepended != null) {
            applicationPipDepended.x(f, f2);
        }
        PointF pointF = cf1Var.w0;
        pointF.x = f;
        pointF.y = f2;
    }

    @Override // defpackage.j7f
    public void y(boolean z) {
        sf8 sf8Var;
        ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) this.b;
        if (!ChatMediaViewerScreen.t0(chatMediaViewerScreen) || (sf8Var = chatMediaViewerScreen.E0) == null) {
            return;
        }
        sf8Var.b(z ? 3 : 2);
    }

    @Override // defpackage.j7f
    public void y0() {
        sf8 sf8Var;
        ChatMediaViewerScreen chatMediaViewerScreen = (ChatMediaViewerScreen) this.b;
        if (!ChatMediaViewerScreen.t0(chatMediaViewerScreen) || (sf8Var = chatMediaViewerScreen.E0) == null) {
            return;
        }
        sf8Var.b(4);
    }

    public void z(int i, boolean z) {
        ui5 ui5Var = (ui5) this.b;
        if (z) {
            ui5Var.a(i);
        } else {
            ui5Var.getClass();
        }
    }

    public ea6(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new ui5(1);
                break;
            case 3:
                this.b = new CopyOnWriteArrayList();
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                this.b = new yze(10);
                break;
            case 25:
                this.b = new LinkedHashSet();
                break;
            case 28:
                this.b = new om3();
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public ea6(CameraCaptureSession cameraCaptureSession) {
        this.a = 6;
        this.b = new b2b(cameraCaptureSession, (h2g) null);
    }

    public ea6(Context context) {
        boolean zIsEmpty;
        this.a = 29;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(gq3.c(context), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                synchronized (this) {
                    sharedPreferences.edit().clear().commit();
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                e.getMessage();
            }
        }
    }

    public ea6(ByteBuffer byteBuffer) {
        this.a = 21;
        this.b = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
