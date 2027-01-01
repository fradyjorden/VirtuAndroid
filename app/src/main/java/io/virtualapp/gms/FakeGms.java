package io.virtualapp.gms;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import androidx.appcompat.app.AlertDialog;

import com.lody.virtual.client.core.VirtualCore;

import io.virtualapp.R;
import io.virtualapp.abs.ui.VUiKit;
import io.virtualapp.utils.DialogUtil;

/**
 * Remote HTTP APK downloading from vaexposed.weishu.me has been removed for security.
 * Only local status checks and uninstall of previously installed packages remain.
 */
public class FakeGms {

    private static final String GMS_PKG = "com.google.android.gms";
    private static final String GSF_PKG = "com.google.android.gsf";
    private static final String STORE_PKG = "com.android.vending";
    private static final String FAKE_GAPPS_PKG = "com.thermatk.android.xf.fakegapps";

    public static void uninstallGms(Activity activity) {
        if (activity == null) {
            return;
        }

        AlertDialog failDialog = new AlertDialog.Builder(activity)
                .setTitle(R.string.uninstall_gms_title)
                .setMessage(R.string.uninstall_gms_content)
                .setPositiveButton(R.string.uninstall_gms_ok, ((dialog1, which1) -> {
                    ProgressDialog dialog = new ProgressDialog(activity);
                    dialog.show();
                    VUiKit.defer().when(() -> {
                        VirtualCore.get().uninstallPackage(GMS_PKG);
                        VirtualCore.get().uninstallPackage(GSF_PKG);
                        VirtualCore.get().uninstallPackage(STORE_PKG);
                        VirtualCore.get().uninstallPackage(FAKE_GAPPS_PKG);
                    }).then((v) -> {
                        dialog.dismiss();
                        AlertDialog hits = new AlertDialog.Builder(activity)
                                .setTitle(R.string.uninstall_gms_title)
                                .setMessage(R.string.uninstall_gms_success)
                                .setPositiveButton(android.R.string.ok, null)
                                .create();
                        DialogUtil.showDialog(hits);

                    }).fail((v) -> dialog.dismiss());
                }))
                .setNegativeButton(android.R.string.cancel, null)
                .create();
        DialogUtil.showDialog(failDialog);
    }

    public static boolean isAlreadyInstalled(Context context) {
        if (context == null) {
            return false;
        }

        return VirtualCore.get().isAppInstalled(GMS_PKG)
                && VirtualCore.get().isAppInstalled(GSF_PKG)
                && VirtualCore.get().isAppInstalled(STORE_PKG)
                && VirtualCore.get().isAppInstalled(FAKE_GAPPS_PKG);
    }

    public static void installGms(Activity activity) {
        if (activity == null) {
            return;
        }

        AlertDialog alertDialog = new AlertDialog.Builder(activity)
                .setTitle(R.string.install_gms_title)
                .setMessage("Remote HTTP download has been disabled for security. Install trusted APKs manually if needed.")
                .setPositiveButton(android.R.string.ok, null)
                .create();
        DialogUtil.showDialog(alertDialog);
    }
}
