package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.MediaCodec;
import android.net.Uri;
import android.util.SparseArray;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.dash.DashManifestStaleException;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.video.VideoViewerWidget;
import org.json.JSONArray;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.upload.workers.UploadDraftMediaWorker;

/* loaded from: classes2.dex */
public class mv4 implements pu, af1, q55, q0c, kj7, i36, nbc, of3, tn1, god, b9f {
    public static final zo4 c = new zo4(20);
    public static final rt2 o = new rt2(new rt2(new h63(new zo4(22), 0), 1), 2);
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ mv4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static mv3 L(File file) throws Exception {
        try {
            String name = file.getName();
            int iE0 = h0e.e0(name, '_', 0, 6);
            if (iE0 < 0) {
                throw new IllegalStateException("Malformed directory name ".concat(name).toString());
            }
            int iO = m4b.o(name.substring(0, iE0));
            long j = Long.parseLong(name.substring(iE0 + 1));
            File fileN = ng5.N(file, "system_info");
            if (!fileN.exists()) {
                throw new IllegalStateException("No system info file".toString());
            }
            File fileN2 = ng5.N(file, "stacktrace");
            if (!fileN2.exists()) {
                throw new IllegalStateException("No stacktrace file".toString());
            }
            return new mv3(j, iO, file.getPath(), fileN.getPath(), ng5.N(file, "tags").getPath(), fileN2.getPath(), ng5.N(file, "all_stacktraces").getPath(), ng5.N(file, "all_logs").getPath());
        } catch (Exception e) {
            ng5.J(file);
            throw e;
        }
    }

    public void C(x39... x39VarArr) {
        for (x39 x39Var : x39VarArr) {
            int i = x39Var.a;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
            Integer numValueOf = Integer.valueOf(i);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            int i2 = x39Var.b;
            if (treeMap2.containsKey(Integer.valueOf(i2))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i2)));
                x39Var.toString();
            }
            treeMap2.put(Integer.valueOf(i2), x39Var);
        }
    }

    public void D(int i, int i2, q74 q74Var) throws ParserException {
        int i3;
        long j;
        int i4;
        int i5;
        int i6;
        xw7 xw7Var = (xw7) this.b;
        SparseArray sparseArray = xw7Var.c;
        int i7 = 4;
        int i8 = 0;
        int i9 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (xw7Var.G != 2) {
                    return;
                }
                vw7 vw7Var = (vw7) sparseArray.get(xw7Var.M);
                if (xw7Var.P != 4 || !"V_VP9".equals(vw7Var.b)) {
                    q74Var.z(i2);
                    return;
                }
                yze yzeVar = xw7Var.n;
                yzeVar.E(i2);
                q74Var.i(yzeVar.a, 0, i2, false);
                return;
            }
            if (i == 16877) {
                xw7Var.b(i);
                vw7 vw7Var2 = xw7Var.u;
                int i10 = vw7Var2.g;
                if (i10 != 1685485123 && i10 != 1685480259) {
                    q74Var.z(i2);
                    return;
                }
                byte[] bArr = new byte[i2];
                vw7Var2.N = bArr;
                q74Var.i(bArr, 0, i2, false);
                return;
            }
            if (i == 16981) {
                xw7Var.b(i);
                vw7 vw7Var3 = xw7Var.u;
                byte[] bArr2 = new byte[i2];
                vw7Var3.i = bArr2;
                q74Var.i(bArr2, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr3 = new byte[i2];
                q74Var.i(bArr3, 0, i2, false);
                xw7Var.b(i);
                xw7Var.u.j = new yoe(1, 0, 0, bArr3);
                return;
            }
            if (i == 21419) {
                yze yzeVar2 = xw7Var.i;
                Arrays.fill(yzeVar2.a, (byte) 0);
                q74Var.i(yzeVar2.a, 4 - i2, i2, false);
                yzeVar2.H(0);
                xw7Var.w = (int) yzeVar2.w();
                return;
            }
            if (i == 25506) {
                xw7Var.b(i);
                vw7 vw7Var4 = xw7Var.u;
                byte[] bArr4 = new byte[i2];
                vw7Var4.k = bArr4;
                q74Var.i(bArr4, 0, i2, false);
                return;
            }
            if (i != 30322) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unexpected id: ");
                sb.append(i);
                throw ParserException.a(null, sb.toString());
            }
            xw7Var.b(i);
            vw7 vw7Var5 = xw7Var.u;
            byte[] bArr5 = new byte[i2];
            vw7Var5.v = bArr5;
            q74Var.i(bArr5, 0, i2, false);
            return;
        }
        int i11 = xw7Var.G;
        yze yzeVar3 = xw7Var.g;
        if (i11 == 0) {
            yze yzeVar4 = xw7Var.b;
            xw7Var.M = (int) yzeVar4.B(q74Var, false, true, 8);
            xw7Var.N = yzeVar4.c;
            xw7Var.I = -9223372036854775807L;
            xw7Var.G = 1;
            yzeVar3.E(0);
        }
        vw7 vw7Var6 = (vw7) sparseArray.get(xw7Var.M);
        if (vw7Var6 == null) {
            q74Var.z(i2 - xw7Var.N);
            xw7Var.G = 0;
            return;
        }
        vw7Var6.X.getClass();
        if (xw7Var.G == 1) {
            xw7Var.f(q74Var, 3);
            int i12 = (yzeVar3.a[2] & 6) >> 1;
            if (i12 == 0) {
                xw7Var.K = 1;
                int[] iArr = xw7Var.L;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                xw7Var.L = iArr;
                iArr[0] = (i2 - xw7Var.N) - 3;
            } else {
                xw7Var.f(q74Var, 4);
                int i13 = (yzeVar3.a[3] & 255) + 1;
                xw7Var.K = i13;
                int[] iArr2 = xw7Var.L;
                if (iArr2 == null) {
                    iArr2 = new int[i13];
                } else if (iArr2.length < i13) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i13)];
                }
                xw7Var.L = iArr2;
                if (i12 == 2) {
                    int i14 = (i2 - xw7Var.N) - 4;
                    int i15 = xw7Var.K;
                    Arrays.fill(iArr2, 0, i15, i14 / i15);
                } else {
                    if (i12 != 1) {
                        if (i12 != 3) {
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unexpected lacing value: ");
                            sb2.append(i12);
                            throw ParserException.a(null, sb2.toString());
                        }
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            int i18 = xw7Var.K - i9;
                            if (i16 >= i18) {
                                xw7Var.L[i18] = ((i2 - xw7Var.N) - i7) - i17;
                                break;
                            }
                            xw7Var.L[i16] = i8;
                            int i19 = i7 + 1;
                            xw7Var.f(q74Var, i19);
                            if (yzeVar3.a[i7] == 0) {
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
                                if ((yzeVar3.a[i7] & i22) != 0) {
                                    int i23 = i19 + i20;
                                    xw7Var.f(q74Var, i23);
                                    j = yzeVar3.a[i7] & 255 & (~i22);
                                    while (i19 < i23) {
                                        j = (j << 8) | (yzeVar3.a[i19] & 255);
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
                            int[] iArr3 = xw7Var.L;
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
                        i4 = xw7Var.K - 1;
                        if (i26 >= i4) {
                            break;
                        }
                        xw7Var.L[i26] = 0;
                        while (true) {
                            i5 = i7 + 1;
                            xw7Var.f(q74Var, i5);
                            int i28 = yzeVar3.a[i7] & 255;
                            int[] iArr4 = xw7Var.L;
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
                    xw7Var.L[i4] = ((i2 - xw7Var.N) - i7) - i27;
                }
            }
            byte[] bArr6 = yzeVar3.a;
            xw7Var.H = xw7Var.k((bArr6[1] & 255) | (bArr6[0] << 8)) + xw7Var.B;
            xw7Var.O = (vw7Var6.d == 2 || (i == 163 && (yzeVar3.a[2] & 128) == 128)) ? 1 : 0;
            xw7Var.G = 2;
            xw7Var.J = 0;
            i3 = 163;
        } else {
            i3 = 163;
        }
        if (i == i3) {
            while (true) {
                int i29 = xw7Var.J;
                if (i29 >= xw7Var.K) {
                    xw7Var.G = 0;
                    return;
                } else {
                    xw7Var.c(vw7Var6, xw7Var.H + ((xw7Var.J * vw7Var6.e) / 1000), xw7Var.O, xw7Var.l(q74Var, vw7Var6, xw7Var.L[i29]), 0);
                    xw7Var.J++;
                }
            }
        } else {
            while (true) {
                int i30 = xw7Var.J;
                if (i30 >= xw7Var.K) {
                    return;
                }
                int[] iArr5 = xw7Var.L;
                iArr5[i30] = xw7Var.l(q74Var, vw7Var6, iArr5[i30]);
                xw7Var.J++;
            }
        }
    }

    public ByteBuffer E() {
        return ((Image.Plane) this.b).getBuffer();
    }

    public int F() {
        return ((Image.Plane) this.b).getPixelStride();
    }

    @Override // defpackage.b9f
    public void G(Surface surface) {
        k7f k7fVarZ0;
        String str = ((VideoViewerWidget) this.b).a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Media viewer. Video viewer, set surface " + surface, null);
        }
        i9f i9fVarN0 = ((VideoViewerWidget) this.b).n0();
        if (i9fVarN0 == null || (k7fVarZ0 = ((ChatMediaViewerScreen) i9fVarN0).z0()) == null) {
            return;
        }
        k7fVarZ0.L0(surface);
    }

    public int H() {
        return ((Image.Plane) this.b).getRowStride();
    }

    public void I(int i, long j) throws ParserException {
        xw7 xw7Var = (xw7) this.b;
        xw7Var.getClass();
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw ParserException.a(null, sb.toString());
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw ParserException.a(null, sb2.toString());
        }
        int i2 = 3;
        switch (i) {
            case 131:
                xw7Var.b(i);
                xw7Var.u.d = (int) j;
                return;
            case 136:
                xw7Var.b(i);
                xw7Var.u.V = j == 1;
                return;
            case 155:
                xw7Var.I = xw7Var.k(j);
                return;
            case 159:
                xw7Var.b(i);
                xw7Var.u.O = (int) j;
                return;
            case 176:
                xw7Var.b(i);
                xw7Var.u.m = (int) j;
                return;
            case 179:
                xw7Var.a(i);
                xw7Var.C.a(xw7Var.k(j));
                return;
            case 186:
                xw7Var.b(i);
                xw7Var.u.n = (int) j;
                return;
            case 215:
                xw7Var.b(i);
                xw7Var.u.c = (int) j;
                return;
            case 231:
                xw7Var.B = xw7Var.k(j);
                return;
            case 238:
                xw7Var.P = (int) j;
                return;
            case 241:
                if (xw7Var.E) {
                    return;
                }
                xw7Var.a(i);
                xw7Var.D.a(j);
                xw7Var.E = true;
                return;
            case 251:
                xw7Var.Q = true;
                return;
            case 16871:
                xw7Var.b(i);
                xw7Var.u.g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(50);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw ParserException.a(null, sb3.toString());
            case 17029:
                if (j < 1 || j > 2) {
                    StringBuilder sb4 = new StringBuilder(53);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw ParserException.a(null, sb4.toString());
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb5 = new StringBuilder(50);
                sb5.append("EBMLReadVersion ");
                sb5.append(j);
                sb5.append(" not supported");
                throw ParserException.a(null, sb5.toString());
            case 18401:
                if (j == 5) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(49);
                sb6.append("ContentEncAlgo ");
                sb6.append(j);
                sb6.append(" not supported");
                throw ParserException.a(null, sb6.toString());
            case 18408:
                if (j == 1) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(56);
                sb7.append("AESSettingsCipherMode ");
                sb7.append(j);
                sb7.append(" not supported");
                throw ParserException.a(null, sb7.toString());
            case 21420:
                xw7Var.x = j + xw7Var.q;
                return;
            case 21432:
                int i3 = (int) j;
                xw7Var.b(i);
                if (i3 == 0) {
                    xw7Var.u.w = 0;
                    return;
                }
                if (i3 == 1) {
                    xw7Var.u.w = 2;
                    return;
                } else if (i3 == 3) {
                    xw7Var.u.w = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    xw7Var.u.w = 3;
                    return;
                }
            case 21680:
                xw7Var.b(i);
                xw7Var.u.o = (int) j;
                return;
            case 21682:
                xw7Var.b(i);
                xw7Var.u.q = (int) j;
                return;
            case 21690:
                xw7Var.b(i);
                xw7Var.u.p = (int) j;
                return;
            case 21930:
                xw7Var.b(i);
                xw7Var.u.U = j == 1;
                return;
            case 21998:
                xw7Var.b(i);
                xw7Var.u.f = (int) j;
                return;
            case 22186:
                xw7Var.b(i);
                xw7Var.u.R = j;
                return;
            case 22203:
                xw7Var.b(i);
                xw7Var.u.S = j;
                return;
            case 25188:
                xw7Var.b(i);
                xw7Var.u.P = (int) j;
                return;
            case 30321:
                xw7Var.b(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    xw7Var.u.r = 0;
                    return;
                }
                if (i4 == 1) {
                    xw7Var.u.r = 1;
                    return;
                } else if (i4 == 2) {
                    xw7Var.u.r = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    xw7Var.u.r = 3;
                    return;
                }
            case 2352003:
                xw7Var.b(i);
                xw7Var.u.e = (int) j;
                return;
            case 2807729:
                xw7Var.r = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        xw7Var.b(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            xw7Var.u.A = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            xw7Var.u.A = 1;
                            return;
                        }
                    case 21946:
                        xw7Var.b(i);
                        int i6 = (int) j;
                        if (i6 != 1) {
                            if (i6 == 16) {
                                i2 = 6;
                            } else if (i6 == 18) {
                                i2 = 7;
                            } else if (i6 != 6 && i6 != 7) {
                                i2 = -1;
                            }
                        }
                        if (i2 != -1) {
                            xw7Var.u.z = i2;
                            return;
                        }
                        return;
                    case 21947:
                        xw7Var.b(i);
                        xw7Var.u.x = true;
                        int iA = y23.a((int) j);
                        if (iA != -1) {
                            xw7Var.u.y = iA;
                            return;
                        }
                        return;
                    case 21948:
                        xw7Var.b(i);
                        xw7Var.u.B = (int) j;
                        return;
                    case 21949:
                        xw7Var.b(i);
                        xw7Var.u.C = (int) j;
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
        ((fw) this.b).o(j, list, false, true);
        return jueVar;
    }

    public void K(ym8 ym8Var) {
        String str = ym8Var.Z;
        udd.p("mv4", "got broken message element, text: %s, elements: %s", Integer.valueOf(str != null ? str.length() : 0), ym8Var.G0);
        ((bd) this.b).f("MENTION_BROKEN_RANGE");
    }

    public mv3 M(int i, Throwable th, c9e c9eVar, List list, Map map, List list2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, e22.a), 8192);
        try {
            pa2.b(th, bufferedWriter);
            urd.l(bufferedWriter, null);
            return N(i, byteArrayOutputStream.toByteArray(), c9eVar, list, map, list2);
        } finally {
        }
    }

    @Override // defpackage.b9f
    public int M0() {
        v2f v2fVar = ((VideoViewerWidget) this.b).w0;
        if (v2fVar != null) {
            return v2fVar.getHeight();
        }
        return 0;
    }

    public mv3 N(int i, byte[] bArr, c9e c9eVar, List list, Map map, List list2) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = xs7.B();
        Context context = (Context) this.b;
        File fileN = ng5.N(new File(context.getCacheDir(), strB.equals(context.getPackageName()) ? "tracer" : "tracer-" + Uri.encode(strB.replace(':', '-'))), "crashes");
        StringBuilder sb = new StringBuilder();
        switch (i) {
            case 1:
                str = "CRASH";
                break;
            case 2:
                str = "NON_FATAL";
                break;
            case 3:
                str = "FATAL";
                break;
            case 4:
                str = "ERROR";
                break;
            case 5:
                str = "WARNING";
                break;
            case 6:
                str = "NOTICE";
                break;
            case 7:
                str = "INFO";
                break;
            case 8:
                str = "DEBUG";
                break;
            case 9:
                str = "MINIDUMP";
                break;
            case 10:
                str = "ANR";
                break;
            default:
                throw null;
        }
        sb.append(str);
        sb.append('_');
        sb.append(jCurrentTimeMillis);
        File fileN2 = ng5.N(fileN, sb.toString());
        if (fileN2.exists()) {
            fileN2.getName();
            return null;
        }
        try {
            h2g.t(fileN2);
            File fileN3 = ng5.N(fileN2, "stacktrace");
            FileOutputStream fileOutputStream = new FileOutputStream(fileN3);
            try {
                fileOutputStream.write(bArr);
                urd.l(fileOutputStream, null);
                File fileN4 = ng5.N(fileN2, "system_info");
                ng5.O(fileN4, xs7.S(c9eVar).toString());
                File fileN5 = ng5.N(fileN2, "tags");
                if (!list.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    ng5.O(fileN5, jSONArray.toString());
                }
                File fileN6 = ng5.N(fileN2, "all_stacktraces");
                int i2 = 0;
                if (!map.isEmpty()) {
                    TreeMap treeMap = new TreeMap(c);
                    treeMap.putAll(map);
                    PrintWriter printWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileN6), e22.a), 8192));
                    try {
                        for (Map.Entry entry : treeMap.entrySet()) {
                            Thread thread = (Thread) entry.getKey();
                            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) entry.getValue();
                            printWriter.append((CharSequence) "Thread: ").append((CharSequence) thread.getName()).append((CharSequence) " (").append((CharSequence) thread.getState().toString()).append((CharSequence) ")");
                            printWriter.append('\n');
                            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                                pa2.d(stackTraceElement, printWriter, 0, 6);
                            }
                        }
                        urd.l(printWriter, null);
                    } finally {
                    }
                }
                File fileN7 = ng5.N(fileN2, "all_logs");
                if (!list2.isEmpty()) {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileN7), 8192);
                    try {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            int i3 = i2 + 1;
                            ((mn7) it2.next()).a(bufferedOutputStream, i2);
                            i2 = i3;
                        }
                        urd.l(bufferedOutputStream, null);
                    } finally {
                    }
                }
                return new mv3(jCurrentTimeMillis, i, fileN2.getPath(), fileN4.getPath(), fileN5.getPath(), fileN3.getPath(), fileN6.getPath(), fileN7.getPath());
            } finally {
            }
        } catch (IOException unused) {
            ng5.J(fileN2);
            return null;
        }
    }

    public void P(CaptureRequest.Key key, Object obj) {
        ha3 ha3Var = ha3.c;
        ((fc9) this.b).g(js1.Q(key), ha3Var, obj);
    }

    @Override // defpackage.b9f
    public int R() {
        v2f v2fVar = ((VideoViewerWidget) this.b).w0;
        if (v2fVar != null) {
            return v2fVar.getWidth();
        }
        return 0;
    }

    @Override // defpackage.i36, defpackage.zhd
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                Throwable th = (Throwable) obj;
                Objects.requireNonNull(th, "error is null");
                ((of3) this.b).accept(new um9(new yo9(th)));
                break;
            case 19:
                List<ym8> list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    for (ym8 ym8Var : list) {
                        List list2 = ym8Var.G0;
                        if (list2 != null && !list2.isEmpty()) {
                            String str = ym8Var.Z;
                            if (str == null || str.length() == 0) {
                                K(ym8Var);
                            } else {
                                for (dp8 dp8Var : ym8Var.G0) {
                                    short s = dp8Var.o;
                                    if (s < 0 || s + dp8Var.X > str.length()) {
                                        K(ym8Var);
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 22:
                udd.s(((r0d) this.b).X, "onSuccess", (Throwable) obj);
                break;
            default:
                ((UploadDraftMediaWorker) this.b).e((Throwable) obj);
                break;
        }
    }

    @Override // defpackage.kj7
    public void c() throws DashManifestStaleException {
        ty3 ty3Var = (ty3) this.b;
        ty3Var.A.c();
        DashManifestStaleException dashManifestStaleException = ty3Var.C;
        if (dashManifestStaleException != null) {
            throw dashManifestStaleException;
        }
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        boolean z = th instanceof MediaCodec.CodecException;
        ea6 ea6Var = (ea6) this.b;
        if (!z) {
            ((xx4) ea6Var.b).b(0, th.getMessage(), th);
            return;
        }
        xx4 xx4Var = (xx4) ea6Var.b;
        MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
        xx4Var.getClass();
        xx4Var.b(1, codecException.getMessage(), codecException);
    }

    @Override // defpackage.nbc
    public void g(Object obj) {
        ((zi5) this.b).b.g((byte[]) obj);
    }

    @Override // defpackage.q0c
    public ia3 getConfig() {
        return (ia3) this.b;
    }

    @Override // defpackage.b9f
    public int j() {
        v2f v2fVar = ((VideoViewerWidget) this.b).w0;
        return 2;
    }

    @Override // defpackage.q55
    public ob9 o() {
        throw null;
    }

    @Override // defpackage.b9f
    public void onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        String str = ((VideoViewerWidget) this.b).a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Media viewer. Video viewer, surface destroyed " + surfaceTexture, null);
        }
    }

    @Override // defpackage.af1
    public PointF q() {
        return ((cf1) this.b).w0;
    }

    @Override // defpackage.god
    public fod w() {
        return (zl3) this.b;
    }

    @Override // defpackage.af1
    public void x(float f, float f2) {
        k77[] k77VarArr = cf1.B0;
        PointF pointF = ((cf1) this.b).w0;
        pointF.x = f;
        pointF.y = f2;
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        og7 og7Var = (og7) this.b;
        e07.p("The result can only set once!", og7Var.Y == null);
        og7Var.Y = sn1Var;
        return "ListFuture[" + this + "]";
    }

    public mv4(Resources resources) throws Resources.NotFoundException, IOException {
        this.a = 0;
        udd.q(mv4.class.getName(), "Create emoji tree from bin. Start");
        try {
            InputStream inputStreamOpenRawResource = resources.openRawResource(q9a.a);
            try {
                byte[] bArr = new byte[4];
                inputStreamOpenRawResource.read(bArr);
                int i = 0;
                char c2 = '\b';
                this.b = new long[(bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8)];
                byte[] bArr2 = new byte[inputStreamOpenRawResource.available() & (-8)];
                int i2 = 0;
                while (true) {
                    int i3 = inputStreamOpenRawResource.read(bArr2);
                    if (i3 == -1) {
                        udd.q(mv4.class.getName(), "Create emoji tree from bin. Finish. Size:" + ((long[]) this.b).length);
                        inputStreamOpenRawResource.close();
                        return;
                    }
                    int i4 = i3 / 8;
                    int i5 = i;
                    while (i5 < i4) {
                        int i6 = i5 * 8;
                        ((long[]) this.b)[i2 + i5] = ((bArr2[i6 + 1] & 255) << 48) | (bArr2[i6] << 56) | ((bArr2[i6 + 2] & 255) << 40) | ((bArr2[i6 + 3] & 255) << 32) | ((bArr2[i6 + 4] & 255) << 24) | ((bArr2[i6 + 5] & 255) << 16) | ((bArr2[i6 + 6] & 255) << 8) | (bArr2[i6 + 7] & 255);
                        i5++;
                        c2 = '\b';
                    }
                    i2 += i4;
                    i = 0;
                }
            } finally {
            }
        } catch (IOException e) {
            udd.s(mv4.class.getName(), "Can't create emoji tree from bin", e);
            throw e;
        }
    }

    public mv4(int i) {
        this.a = i;
        switch (i) {
            case 6:
                this.b = fc9.c();
                break;
            case 8:
                this.b = o23.s0(ie2.o);
                break;
            case 9:
                this.b = new r7e(new ke(13, this));
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                this.b = (SmallDisplaySizeQuirk) zf4.a.j(SmallDisplaySizeQuirk.class);
                break;
            case 21:
                this.b = new LinkedHashMap();
                break;
            case 23:
                this.b = new zl3();
                break;
            case 25:
                this.b = new ConcurrentHashMap();
                break;
            default:
                this.b = new CopyOnWriteArrayList();
                break;
        }
    }
}
