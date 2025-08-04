package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.core.CameraUnavailableException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class h4e {
    public final String i;
    public final oq1 j;
    public final et1 k;
    public final lhd l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public db0 s;
    public final si4 u;
    public final ud x;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final zl3 v = new zl3();
    public final nfc w = new nfc(25);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.util.List] */
    public h4e(Context context, String str, ku1 ku1Var, oq1 oq1Var) throws CameraUnavailableException, NumberFormatException {
        ArrayList arrayListSingletonList;
        int[] outputFormats;
        long[] jArr;
        int[] iArr;
        boolean z;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        str.getClass();
        this.i = str;
        oq1Var.getClass();
        this.j = oq1Var;
        this.l = new lhd(14, (byte) 0);
        this.u = si4.b(context);
        try {
            et1 et1VarA = ku1Var.a(str);
            this.k = et1VarA;
            Integer num = (Integer) et1VarA.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.m = num != null ? num.intValue() : 2;
            int[] iArr2 = (int[]) et1VarA.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr2 != null) {
                for (int i : iArr2) {
                    if (i == 3) {
                        this.n = true;
                    } else if (i == 6) {
                        this.o = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i == 16) {
                        this.r = true;
                    }
                }
            }
            this.x = new ud(this.k);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i4e i4eVar = new i4e();
            j4e j4eVar = j4e.MAXIMUM;
            c3d.l(1, j4eVar, 0L, i4eVar);
            i4e i4eVarH = c3d.h(arrayList2, i4eVar);
            c3d.l(3, j4eVar, 0L, i4eVarH);
            i4e i4eVarH2 = c3d.h(arrayList2, i4eVarH);
            c3d.l(2, j4eVar, 0L, i4eVarH2);
            i4e i4eVarH3 = c3d.h(arrayList2, i4eVarH2);
            j4e j4eVar2 = j4e.PREVIEW;
            i4eVarH3.a(new xa0(1, j4eVar2, 0L));
            c3d.l(3, j4eVar, 0L, i4eVarH3);
            i4e i4eVarH4 = c3d.h(arrayList2, i4eVarH3);
            i4eVarH4.a(new xa0(2, j4eVar2, 0L));
            c3d.l(3, j4eVar, 0L, i4eVarH4);
            i4e i4eVarH5 = c3d.h(arrayList2, i4eVarH4);
            i4eVarH5.a(new xa0(1, j4eVar2, 0L));
            c3d.l(1, j4eVar2, 0L, i4eVarH5);
            i4e i4eVarH6 = c3d.h(arrayList2, i4eVarH5);
            i4eVarH6.a(new xa0(1, j4eVar2, 0L));
            c3d.l(2, j4eVar2, 0L, i4eVarH6);
            i4e i4eVarH7 = c3d.h(arrayList2, i4eVarH6);
            i4eVarH7.a(new xa0(1, j4eVar2, 0L));
            i4eVarH7.a(new xa0(2, j4eVar2, 0L));
            c3d.l(3, j4eVar, 0L, i4eVarH7);
            arrayList2.add(i4eVarH7);
            arrayList.addAll(arrayList2);
            int i2 = this.m;
            j4e j4eVar3 = j4e.RECORD;
            if (i2 == 0 || i2 == 1 || i2 == 3) {
                ArrayList arrayList3 = new ArrayList();
                i4e i4eVar2 = new i4e();
                i4eVar2.a(new xa0(1, j4eVar2, 0L));
                c3d.l(1, j4eVar3, 0L, i4eVar2);
                i4e i4eVarH8 = c3d.h(arrayList3, i4eVar2);
                i4eVarH8.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar3, 0L, i4eVarH8);
                i4e i4eVarH9 = c3d.h(arrayList3, i4eVarH8);
                i4eVarH9.a(new xa0(2, j4eVar2, 0L));
                c3d.l(2, j4eVar3, 0L, i4eVarH9);
                i4e i4eVarH10 = c3d.h(arrayList3, i4eVarH9);
                i4eVarH10.a(new xa0(1, j4eVar2, 0L));
                i4eVarH10.a(new xa0(1, j4eVar3, 0L));
                c3d.l(3, j4eVar3, 0L, i4eVarH10);
                i4e i4eVarH11 = c3d.h(arrayList3, i4eVarH10);
                i4eVarH11.a(new xa0(1, j4eVar2, 0L));
                i4eVarH11.a(new xa0(2, j4eVar3, 0L));
                c3d.l(3, j4eVar3, 0L, i4eVarH11);
                i4e i4eVarH12 = c3d.h(arrayList3, i4eVarH11);
                i4eVarH12.a(new xa0(2, j4eVar2, 0L));
                i4eVarH12.a(new xa0(2, j4eVar2, 0L));
                c3d.l(3, j4eVar, 0L, i4eVarH12);
                arrayList3.add(i4eVarH12);
                arrayList.addAll(arrayList3);
            }
            j4e j4eVar4 = j4e.VGA;
            if (i2 == 1 || i2 == 3) {
                ArrayList arrayList4 = new ArrayList();
                i4e i4eVar3 = new i4e();
                i4eVar3.a(new xa0(1, j4eVar2, 0L));
                c3d.l(1, j4eVar, 0L, i4eVar3);
                i4e i4eVarH13 = c3d.h(arrayList4, i4eVar3);
                i4eVarH13.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH13);
                i4e i4eVarH14 = c3d.h(arrayList4, i4eVarH13);
                i4eVarH14.a(new xa0(2, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH14);
                i4e i4eVarH15 = c3d.h(arrayList4, i4eVarH14);
                i4eVarH15.a(new xa0(1, j4eVar2, 0L));
                i4eVarH15.a(new xa0(1, j4eVar2, 0L));
                c3d.l(3, j4eVar, 0L, i4eVarH15);
                i4e i4eVarH16 = c3d.h(arrayList4, i4eVarH15);
                i4eVarH16.a(new xa0(2, j4eVar4, 0L));
                i4eVarH16.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH16);
                i4e i4eVarH17 = c3d.h(arrayList4, i4eVarH16);
                i4eVarH17.a(new xa0(2, j4eVar4, 0L));
                i4eVarH17.a(new xa0(2, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH17);
                arrayList4.add(i4eVarH17);
                arrayList.addAll(arrayList4);
            }
            if (this.n) {
                ArrayList arrayList5 = new ArrayList();
                i4e i4eVar4 = new i4e();
                c3d.l(5, j4eVar, 0L, i4eVar4);
                i4e i4eVarH18 = c3d.h(arrayList5, i4eVar4);
                i4eVarH18.a(new xa0(1, j4eVar2, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH18);
                i4e i4eVarH19 = c3d.h(arrayList5, i4eVarH18);
                i4eVarH19.a(new xa0(2, j4eVar2, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH19);
                i4e i4eVarH20 = c3d.h(arrayList5, i4eVarH19);
                i4eVarH20.a(new xa0(1, j4eVar2, 0L));
                i4eVarH20.a(new xa0(1, j4eVar2, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH20);
                i4e i4eVarH21 = c3d.h(arrayList5, i4eVarH20);
                i4eVarH21.a(new xa0(1, j4eVar2, 0L));
                i4eVarH21.a(new xa0(2, j4eVar2, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH21);
                i4e i4eVarH22 = c3d.h(arrayList5, i4eVarH21);
                i4eVarH22.a(new xa0(2, j4eVar2, 0L));
                i4eVarH22.a(new xa0(2, j4eVar2, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH22);
                i4e i4eVarH23 = c3d.h(arrayList5, i4eVarH22);
                i4eVarH23.a(new xa0(1, j4eVar2, 0L));
                i4eVarH23.a(new xa0(3, j4eVar, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH23);
                i4e i4eVarH24 = c3d.h(arrayList5, i4eVarH23);
                i4eVarH24.a(new xa0(2, j4eVar2, 0L));
                i4eVarH24.a(new xa0(3, j4eVar, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH24);
                arrayList5.add(i4eVarH24);
                arrayList.addAll(arrayList5);
            }
            if (this.o && i2 == 0) {
                ArrayList arrayList6 = new ArrayList();
                i4e i4eVar5 = new i4e();
                i4eVar5.a(new xa0(1, j4eVar2, 0L));
                c3d.l(1, j4eVar, 0L, i4eVar5);
                i4e i4eVarH25 = c3d.h(arrayList6, i4eVar5);
                i4eVarH25.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH25);
                i4e i4eVarH26 = c3d.h(arrayList6, i4eVarH25);
                i4eVarH26.a(new xa0(2, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH26);
                arrayList6.add(i4eVarH26);
                arrayList.addAll(arrayList6);
            }
            if (i2 == 3) {
                ArrayList arrayList7 = new ArrayList();
                i4e i4eVar6 = new i4e();
                i4eVar6.a(new xa0(1, j4eVar2, 0L));
                i4eVar6.a(new xa0(1, j4eVar4, 0L));
                i4eVar6.a(new xa0(2, j4eVar, 0L));
                c3d.l(5, j4eVar, 0L, i4eVar6);
                i4e i4eVarH27 = c3d.h(arrayList7, i4eVar6);
                i4eVarH27.a(new xa0(1, j4eVar2, 0L));
                i4eVarH27.a(new xa0(1, j4eVar4, 0L));
                i4eVarH27.a(new xa0(3, j4eVar, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH27);
                arrayList7.add(i4eVarH27);
                arrayList.addAll(arrayList7);
            }
            ArrayList arrayList8 = this.a;
            arrayList8.addAll(arrayList);
            if (((ExtraSupportedSurfaceCombinationsQuirk) this.l.b) == null) {
                arrayListSingletonList = new ArrayList();
            } else {
                i4e i4eVar7 = ExtraSupportedSurfaceCombinationsQuirk.a;
                String str2 = Build.DEVICE;
                if ("heroqltevzw".equalsIgnoreCase(str2) || "heroqltetmo".equalsIgnoreCase(str2)) {
                    ArrayList arrayList9 = new ArrayList();
                    arrayListSingletonList = arrayList9;
                    if (this.i.equals("1")) {
                        arrayList9.add(ExtraSupportedSurfaceCombinationsQuirk.a);
                        arrayListSingletonList = arrayList9;
                    }
                } else {
                    arrayListSingletonList = ((!"google".equalsIgnoreCase(Build.BRAND) ? false : ExtraSupportedSurfaceCombinationsQuirk.c.contains(Build.MODEL.toUpperCase(Locale.US))) || ExtraSupportedSurfaceCombinationsQuirk.e()) ? Collections.singletonList(ExtraSupportedSurfaceCombinationsQuirk.b) : Collections.emptyList();
                }
            }
            arrayList8.addAll(arrayListSingletonList);
            if (this.r) {
                ArrayList arrayList10 = new ArrayList();
                i4e i4eVar8 = new i4e();
                j4e j4eVar5 = j4e.ULTRA_MAXIMUM;
                i4eVar8.a(new xa0(2, j4eVar5, 0L));
                i4eVar8.a(new xa0(1, j4eVar2, 0L));
                c3d.l(1, j4eVar3, 0L, i4eVar8);
                i4e i4eVarH28 = c3d.h(arrayList10, i4eVar8);
                i4eVarH28.a(new xa0(3, j4eVar5, 0L));
                i4eVarH28.a(new xa0(1, j4eVar2, 0L));
                c3d.l(1, j4eVar3, 0L, i4eVarH28);
                i4e i4eVarH29 = c3d.h(arrayList10, i4eVarH28);
                i4eVarH29.a(new xa0(5, j4eVar5, 0L));
                i4eVarH29.a(new xa0(1, j4eVar2, 0L));
                c3d.l(1, j4eVar3, 0L, i4eVarH29);
                i4e i4eVarH30 = c3d.h(arrayList10, i4eVarH29);
                i4eVarH30.a(new xa0(2, j4eVar5, 0L));
                i4eVarH30.a(new xa0(1, j4eVar2, 0L));
                c3d.l(3, j4eVar, 0L, i4eVarH30);
                i4e i4eVarH31 = c3d.h(arrayList10, i4eVarH30);
                i4eVarH31.a(new xa0(3, j4eVar5, 0L));
                i4eVarH31.a(new xa0(1, j4eVar2, 0L));
                c3d.l(3, j4eVar, 0L, i4eVarH31);
                i4e i4eVarH32 = c3d.h(arrayList10, i4eVarH31);
                i4eVarH32.a(new xa0(5, j4eVar5, 0L));
                i4eVarH32.a(new xa0(1, j4eVar2, 0L));
                c3d.l(3, j4eVar, 0L, i4eVarH32);
                i4e i4eVarH33 = c3d.h(arrayList10, i4eVarH32);
                i4eVarH33.a(new xa0(2, j4eVar5, 0L));
                i4eVarH33.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH33);
                i4e i4eVarH34 = c3d.h(arrayList10, i4eVarH33);
                i4eVarH34.a(new xa0(3, j4eVar5, 0L));
                i4eVarH34.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH34);
                i4e i4eVarH35 = c3d.h(arrayList10, i4eVarH34);
                i4eVarH35.a(new xa0(5, j4eVar5, 0L));
                i4eVarH35.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH35);
                i4e i4eVarH36 = c3d.h(arrayList10, i4eVarH35);
                i4eVarH36.a(new xa0(2, j4eVar5, 0L));
                i4eVarH36.a(new xa0(1, j4eVar2, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH36);
                i4e i4eVarH37 = c3d.h(arrayList10, i4eVarH36);
                i4eVarH37.a(new xa0(3, j4eVar5, 0L));
                i4eVarH37.a(new xa0(1, j4eVar2, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH37);
                i4e i4eVarH38 = c3d.h(arrayList10, i4eVarH37);
                i4eVarH38.a(new xa0(5, j4eVar5, 0L));
                i4eVarH38.a(new xa0(1, j4eVar2, 0L));
                c3d.l(5, j4eVar, 0L, i4eVarH38);
                arrayList10.add(i4eVarH38);
                this.b.addAll(arrayList10);
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.p = zHasSystemFeature;
            j4e j4eVar6 = j4e.s1440p;
            if (zHasSystemFeature) {
                ArrayList arrayList11 = new ArrayList();
                i4e i4eVar9 = new i4e();
                c3d.l(2, j4eVar6, 0L, i4eVar9);
                i4e i4eVarH39 = c3d.h(arrayList11, i4eVar9);
                c3d.l(1, j4eVar6, 0L, i4eVarH39);
                i4e i4eVarH40 = c3d.h(arrayList11, i4eVarH39);
                c3d.l(3, j4eVar6, 0L, i4eVarH40);
                i4e i4eVarH41 = c3d.h(arrayList11, i4eVarH40);
                j4e j4eVar7 = j4e.s720p;
                i4eVarH41.a(new xa0(2, j4eVar7, 0L));
                c3d.l(3, j4eVar6, 0L, i4eVarH41);
                i4e i4eVarH42 = c3d.h(arrayList11, i4eVarH41);
                i4eVarH42.a(new xa0(1, j4eVar7, 0L));
                c3d.l(3, j4eVar6, 0L, i4eVarH42);
                i4e i4eVarH43 = c3d.h(arrayList11, i4eVarH42);
                i4eVarH43.a(new xa0(2, j4eVar7, 0L));
                c3d.l(2, j4eVar6, 0L, i4eVarH43);
                i4e i4eVarH44 = c3d.h(arrayList11, i4eVarH43);
                i4eVarH44.a(new xa0(2, j4eVar7, 0L));
                c3d.l(1, j4eVar6, 0L, i4eVarH44);
                i4e i4eVarH45 = c3d.h(arrayList11, i4eVarH44);
                i4eVarH45.a(new xa0(1, j4eVar7, 0L));
                c3d.l(2, j4eVar6, 0L, i4eVarH45);
                i4e i4eVarH46 = c3d.h(arrayList11, i4eVarH45);
                i4eVarH46.a(new xa0(1, j4eVar7, 0L));
                c3d.l(1, j4eVar6, 0L, i4eVarH46);
                arrayList11.add(i4eVarH46);
                this.c.addAll(arrayList11);
            }
            if (this.x.b) {
                ArrayList arrayList12 = new ArrayList();
                i4e i4eVar10 = new i4e();
                c3d.l(1, j4eVar, 0L, i4eVar10);
                i4e i4eVarH47 = c3d.h(arrayList12, i4eVar10);
                c3d.l(2, j4eVar, 0L, i4eVarH47);
                i4e i4eVarH48 = c3d.h(arrayList12, i4eVarH47);
                i4eVarH48.a(new xa0(1, j4eVar2, 0L));
                c3d.l(3, j4eVar, 0L, i4eVarH48);
                i4e i4eVarH49 = c3d.h(arrayList12, i4eVarH48);
                i4eVarH49.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH49);
                i4e i4eVarH50 = c3d.h(arrayList12, i4eVarH49);
                i4eVarH50.a(new xa0(2, j4eVar2, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH50);
                i4e i4eVarH51 = c3d.h(arrayList12, i4eVarH50);
                i4eVarH51.a(new xa0(1, j4eVar2, 0L));
                c3d.l(1, j4eVar3, 0L, i4eVarH51);
                i4e i4eVarH52 = c3d.h(arrayList12, i4eVarH51);
                i4eVarH52.a(new xa0(1, j4eVar2, 0L));
                i4eVarH52.a(new xa0(1, j4eVar3, 0L));
                c3d.l(2, j4eVar3, 0L, i4eVarH52);
                i4e i4eVarH53 = c3d.h(arrayList12, i4eVarH52);
                i4eVarH53.a(new xa0(1, j4eVar2, 0L));
                i4eVarH53.a(new xa0(1, j4eVar3, 0L));
                c3d.l(3, j4eVar3, 0L, i4eVarH53);
                arrayList12.add(i4eVarH53);
                this.f.addAll(arrayList12);
            }
            fzd fzdVar = (fzd) this.k.b().a;
            fzdVar.getClass();
            try {
                outputFormats = ((StreamConfigurationMap) fzdVar.b).getOutputFormats();
            } catch (IllegalArgumentException | NullPointerException unused) {
                outputFormats = null;
            }
            int[] iArr3 = outputFormats != null ? (int[]) outputFormats.clone() : null;
            if (iArr3 != null) {
                int length = iArr3.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    if (iArr3[i3] == 4101) {
                        ArrayList arrayList13 = new ArrayList();
                        i4e i4eVar11 = new i4e();
                        c3d.l(4, j4eVar, 0L, i4eVar11);
                        i4e i4eVarH54 = c3d.h(arrayList13, i4eVar11);
                        i4eVarH54.a(new xa0(1, j4eVar2, 0L));
                        c3d.l(4, j4eVar, 0L, i4eVarH54);
                        arrayList13.add(i4eVarH54);
                        this.g.addAll(arrayList13);
                        break;
                    }
                    i3++;
                }
            }
            et1 et1Var = this.k;
            z80 z80Var = pzd.a;
            int i4 = Build.VERSION.SDK_INT;
            boolean z2 = (i4 < 33 || (jArr = (long[]) et1Var.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
            this.q = z2;
            if (z2 && i4 >= 33) {
                ArrayList arrayList14 = new ArrayList();
                i4e i4eVar12 = new i4e();
                c3d.l(1, j4eVar6, 4L, i4eVar12);
                i4e i4eVarH55 = c3d.h(arrayList14, i4eVar12);
                c3d.l(2, j4eVar6, 4L, i4eVarH55);
                i4e i4eVarH56 = c3d.h(arrayList14, i4eVarH55);
                c3d.l(1, j4eVar3, 3L, i4eVarH56);
                i4e i4eVarH57 = c3d.h(arrayList14, i4eVarH56);
                c3d.l(2, j4eVar3, 3L, i4eVarH57);
                i4e i4eVarH58 = c3d.h(arrayList14, i4eVarH57);
                c3d.l(3, j4eVar, 2L, i4eVarH58);
                i4e i4eVarH59 = c3d.h(arrayList14, i4eVarH58);
                c3d.l(2, j4eVar, 2L, i4eVarH59);
                i4e i4eVarH60 = c3d.h(arrayList14, i4eVarH59);
                i4eVarH60.a(new xa0(1, j4eVar2, 1L));
                c3d.l(3, j4eVar, 2L, i4eVarH60);
                i4e i4eVarH61 = c3d.h(arrayList14, i4eVarH60);
                i4eVarH61.a(new xa0(1, j4eVar2, 1L));
                c3d.l(2, j4eVar, 2L, i4eVarH61);
                i4e i4eVarH62 = c3d.h(arrayList14, i4eVarH61);
                i4eVarH62.a(new xa0(1, j4eVar2, 1L));
                c3d.l(1, j4eVar3, 3L, i4eVarH62);
                i4e i4eVarH63 = c3d.h(arrayList14, i4eVarH62);
                i4eVarH63.a(new xa0(1, j4eVar2, 1L));
                c3d.l(2, j4eVar3, 3L, i4eVarH63);
                i4e i4eVarH64 = c3d.h(arrayList14, i4eVarH63);
                i4eVarH64.a(new xa0(1, j4eVar2, 1L));
                c3d.l(2, j4eVar2, 1L, i4eVarH64);
                i4e i4eVarH65 = c3d.h(arrayList14, i4eVarH64);
                i4eVarH65.a(new xa0(1, j4eVar2, 1L));
                i4eVarH65.a(new xa0(1, j4eVar3, 3L));
                c3d.l(3, j4eVar3, 2L, i4eVarH65);
                i4e i4eVarH66 = c3d.h(arrayList14, i4eVarH65);
                i4eVarH66.a(new xa0(1, j4eVar2, 1L));
                i4eVarH66.a(new xa0(2, j4eVar3, 3L));
                c3d.l(3, j4eVar3, 2L, i4eVarH66);
                i4e i4eVarH67 = c3d.h(arrayList14, i4eVarH66);
                i4eVarH67.a(new xa0(1, j4eVar2, 1L));
                i4eVarH67.a(new xa0(2, j4eVar2, 1L));
                c3d.l(3, j4eVar, 2L, i4eVarH67);
                arrayList14.add(i4eVarH67);
                this.h.addAll(arrayList14);
            }
            et1 et1Var2 = this.k;
            if (i4 < 33 || (iArr = (int[]) et1Var2.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) == null || iArr.length == 0) {
                z = false;
            } else {
                for (int i5 : iArr) {
                    if (i5 == 2) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            if (z && Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList15 = new ArrayList();
                i4e i4eVar13 = new i4e();
                c3d.l(1, j4eVar6, 0L, i4eVar13);
                i4e i4eVarH68 = c3d.h(arrayList15, i4eVar13);
                c3d.l(2, j4eVar6, 0L, i4eVarH68);
                i4e i4eVarH69 = c3d.h(arrayList15, i4eVarH68);
                i4eVarH69.a(new xa0(1, j4eVar6, 0L));
                c3d.l(3, j4eVar, 0L, i4eVarH69);
                i4e i4eVarH70 = c3d.h(arrayList15, i4eVarH69);
                i4eVarH70.a(new xa0(2, j4eVar6, 0L));
                c3d.l(3, j4eVar, 0L, i4eVarH70);
                i4e i4eVarH71 = c3d.h(arrayList15, i4eVarH70);
                i4eVarH71.a(new xa0(1, j4eVar6, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH71);
                i4e i4eVarH72 = c3d.h(arrayList15, i4eVarH71);
                i4eVarH72.a(new xa0(2, j4eVar6, 0L));
                c3d.l(2, j4eVar, 0L, i4eVarH72);
                i4e i4eVarH73 = c3d.h(arrayList15, i4eVarH72);
                i4eVarH73.a(new xa0(1, j4eVar2, 0L));
                c3d.l(1, j4eVar6, 0L, i4eVarH73);
                i4e i4eVarH74 = c3d.h(arrayList15, i4eVarH73);
                i4eVarH74.a(new xa0(2, j4eVar2, 0L));
                c3d.l(1, j4eVar6, 0L, i4eVarH74);
                i4e i4eVarH75 = c3d.h(arrayList15, i4eVarH74);
                i4eVarH75.a(new xa0(1, j4eVar2, 0L));
                c3d.l(2, j4eVar6, 0L, i4eVarH75);
                i4e i4eVarH76 = c3d.h(arrayList15, i4eVarH75);
                i4eVarH76.a(new xa0(2, j4eVar2, 0L));
                c3d.l(2, j4eVar6, 0L, i4eVarH76);
                arrayList15.add(i4eVarH76);
                this.d.addAll(arrayList15);
            }
            b();
        } catch (CameraAccessExceptionCompat e) {
            throw new CameraUnavailableException(e);
        }
    }

    public static Size c(StreamConfigurationMap streamConfigurationMap, int i, boolean z) {
        Size[] highResolutionOutputSizes;
        Size[] outputSizes = i == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        d63 d63Var = new d63(false);
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), d63Var);
        Size size2 = hjd.a;
        if (z && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i)) != null && highResolutionOutputSizes.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), d63Var);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), d63Var);
    }

    public static int e(Range range, Range range2) {
        e07.p("Ranges must not intersect", (range.contains((Range) range2.getUpper()) || range.contains((Range) range2.getLower())) ? false : true);
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int f(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public final boolean a(wa0 wa0Var, List list) {
        List list2;
        HashMap map = this.e;
        if (map.containsKey(wa0Var)) {
            list2 = (List) map.get(wa0Var);
        } else {
            ArrayList arrayList = new ArrayList();
            boolean z = wa0Var.d;
            int i = wa0Var.a;
            if (!z) {
                int i2 = wa0Var.b;
                if (i2 == 8) {
                    if (i != 1) {
                        ArrayList arrayList2 = this.a;
                        if (i != 2) {
                            if (wa0Var.c) {
                                arrayList2 = this.d;
                            }
                            arrayList.addAll(arrayList2);
                        } else {
                            arrayList.addAll(this.b);
                            arrayList.addAll(arrayList2);
                        }
                    } else {
                        list2 = this.c;
                        map.put(wa0Var, list2);
                    }
                } else if (i2 == 10 && i == 0) {
                    arrayList.addAll(this.f);
                }
            } else if (i == 0) {
                arrayList.addAll(this.g);
            }
            list2 = arrayList;
            map.put(wa0Var, list2);
        }
        Iterator it = list2.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 = ((i4e) it.next()).c(list) != null;
            if (z2) {
                break;
            }
        }
        return z2;
    }

    public final void b() throws NumberFormatException {
        Size size;
        Size size2;
        int i;
        oq1 oq1Var;
        CamcorderProfile camcorderProfileA;
        CamcorderProfile camcorderProfileA2;
        Size sizeE = this.u.e();
        try {
            i = Integer.parseInt(this.i);
            oq1Var = this.j;
            camcorderProfileA = null;
            camcorderProfileA2 = oq1Var.b(i, 1) ? oq1Var.a(i, 1) : null;
        } catch (NumberFormatException unused) {
            Size[] outputSizes = ((StreamConfigurationMap) ((fzd) this.k.b().a).b).getOutputSizes(MediaRecorder.class);
            if (outputSizes != null) {
                Arrays.sort(outputSizes, new d63(true));
                int length = outputSizes.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        size = hjd.d;
                        break;
                    }
                    Size size3 = outputSizes[i2];
                    int width = size3.getWidth();
                    Size size4 = hjd.f;
                    if (width <= size4.getWidth() && size3.getHeight() <= size4.getHeight()) {
                        size = size3;
                        break;
                    }
                    i2++;
                }
            } else {
                size = hjd.d;
            }
        }
        if (camcorderProfileA2 != null) {
            size2 = new Size(camcorderProfileA2.videoFrameWidth, camcorderProfileA2.videoFrameHeight);
            this.s = new db0(hjd.c, new HashMap(), sizeE, new HashMap(), size2, new HashMap(), new HashMap());
        }
        size = hjd.d;
        if (oq1Var.b(i, 10)) {
            camcorderProfileA = oq1Var.a(i, 10);
        } else if (oq1Var.b(i, 8)) {
            camcorderProfileA = oq1Var.a(i, 8);
        } else if (oq1Var.b(i, 12)) {
            camcorderProfileA = oq1Var.a(i, 12);
        } else if (oq1Var.b(i, 6)) {
            camcorderProfileA = oq1Var.a(i, 6);
        } else if (oq1Var.b(i, 5)) {
            camcorderProfileA = oq1Var.a(i, 5);
        } else if (oq1Var.b(i, 4)) {
            camcorderProfileA = oq1Var.a(i, 4);
        }
        if (camcorderProfileA != null) {
            size = new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight);
        }
        size2 = size;
        this.s = new db0(hjd.c, new HashMap(), sizeE, new HashMap(), size2, new HashMap(), new HashMap());
    }

    public final List d(wa0 wa0Var, List list) {
        z80 z80Var = pzd.a;
        if (wa0Var.a == 0 && wa0Var.b == 8) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                List listC = ((i4e) it.next()).c(list);
                if (listC != null) {
                    return listC;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x01d0, code lost:
    
        if (r5.contains(r13) != false) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0c57  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0e14  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x04de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023f  */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r11v37, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v54 */
    /* JADX WARN: Type inference failed for: r11v55 */
    /* JADX WARN: Type inference failed for: r11v56 */
    /* JADX WARN: Type inference failed for: r11v57 */
    /* JADX WARN: Type inference failed for: r11v58 */
    /* JADX WARN: Type inference failed for: r39v0, types: [h4e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair g(int r40, java.util.ArrayList r41, java.util.HashMap r42, boolean r43, boolean r44) {
        /*
            Method dump skipped, instructions count: 3883
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4e.g(int, java.util.ArrayList, java.util.HashMap, boolean, boolean):android.util.Pair");
    }

    public final Pair h(int i, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i2, HashMap map, HashMap map2) {
        int outputMinFrameDuration;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k80 k80Var = (k80) it.next();
            arrayList4.add(k80Var.a);
            if (map != null) {
                map.put(Integer.valueOf(arrayList4.size() - 1), k80Var);
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            Size size = (Size) list.get(i3);
            pye pyeVar = (pye) arrayList2.get(((Integer) arrayList3.get(i3)).intValue());
            int inputFormat = pyeVar.getInputFormat();
            arrayList4.add(xa0.b(i, inputFormat, size, i(inputFormat)));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList4.size() - 1), pyeVar);
            }
            try {
                outputMinFrameDuration = (int) (1.0E9d / ((StreamConfigurationMap) this.k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(pyeVar.getInputFormat(), size));
            } catch (Exception unused) {
                outputMinFrameDuration = 0;
            }
            i2 = Math.min(i2, outputMinFrameDuration);
        }
        return new Pair(arrayList4, Integer.valueOf(i2));
    }

    public final db0 i(int i) {
        StreamConfigurationMap streamConfigurationMap;
        ArrayList arrayList = this.t;
        if (!arrayList.contains(Integer.valueOf(i))) {
            j((HashMap) this.s.b, hjd.e, i);
            j((HashMap) this.s.d, hjd.g, i);
            Map map = this.s.f;
            et1 et1Var = this.k;
            Size sizeC = c((StreamConfigurationMap) ((fzd) et1Var.b().a).b, i, true);
            if (sizeC != null) {
                map.put(Integer.valueOf(i), sizeC);
            }
            Map map2 = this.s.g;
            if (Build.VERSION.SDK_INT >= 31 && this.r && (streamConfigurationMap = (StreamConfigurationMap) et1Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) != null) {
                map2.put(Integer.valueOf(i), c(streamConfigurationMap, i, true));
            }
            arrayList.add(Integer.valueOf(i));
        }
        return this.s;
    }

    public final void j(HashMap map, Size size, int i) {
        if (this.p) {
            Size sizeC = c((StreamConfigurationMap) ((fzd) this.k.b().a).b, i, false);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeC != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeC), new d63(false));
            }
            map.put(numValueOf, size);
        }
    }
}
