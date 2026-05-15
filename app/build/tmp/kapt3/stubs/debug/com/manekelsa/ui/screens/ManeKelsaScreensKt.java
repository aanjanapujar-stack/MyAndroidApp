package com.manekelsa.ui.screens;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.FabPosition;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import com.manekelsa.model.SkillCategory;
import com.manekelsa.model.UiState;
import com.manekelsa.model.Worker;
import com.manekelsa.viewmodel.AdminViewModel;
import com.manekelsa.viewmodel.AuthViewModel;
import com.manekelsa.viewmodel.HomeViewModel;
import com.manekelsa.viewmodel.ProfileViewModel;
import com.manekelsa.viewmodel.WorkerDetailsViewModel;
import com.manekelsa.viewmodel.WorkerFormViewModel;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000|\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007\u001aB\u0010\u0006\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\fH\u0007\u001a\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0003\u001a\u001e\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007\u001a$\u0010\u0014\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007\u001a \u0010\u0016\u001a\u00020\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003\u001a<\u0010\u001a\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u001dH\u0007\u001a(\u0010\u001e\u001a\u00020\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00010\bH\u0003\u001a,\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007\u001a\u0014\u0010%\u001a\u00020\u00012\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\'H\u0003\u001aB\u0010(\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020+H\u0007\u001a \u0010,\u001a\u00020\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020.H\u0007\u001a\u0018\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0002\u001a\b\u00104\u001a\u000205H\u0003\u00a8\u00066"}, d2 = {"AdminScreen", "", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/manekelsa/viewmodel/AdminViewModel;", "HomeScreen", "onWorkerClick", "Lkotlin/Function1;", "", "onRegisterWorker", "onProfile", "Lcom/manekelsa/viewmodel/HomeViewModel;", "InfoRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "text", "LoginScreen", "Lcom/manekelsa/viewmodel/AuthViewModel;", "onLoggedIn", "OnboardingScreen", "onFindWorkers", "PhotoPickerPreview", "photoUri", "Landroid/net/Uri;", "onPick", "ProfileScreen", "onLogout", "onAdmin", "Lcom/manekelsa/viewmodel/ProfileViewModel;", "SkillChips", "selected", "Lcom/manekelsa/model/SkillCategory;", "onSelect", "SplashScreen", "authViewModel", "onLoggedOut", "StateMessage", "state", "Lcom/manekelsa/model/UiState;", "WorkerDetailsScreen", "onEdit", "onDeleted", "Lcom/manekelsa/viewmodel/WorkerDetailsViewModel;", "WorkerRegistrationScreen", "onDone", "Lcom/manekelsa/viewmodel/WorkerFormViewModel;", "openWhatsApp", "context", "Landroid/content/Context;", "worker", "Lcom/manekelsa/model/Worker;", "tabColors", "Landroidx/compose/material3/SelectableChipColors;", "app_debug"})
public final class ManeKelsaScreensKt {
    
    @androidx.compose.runtime.Composable()
    public static final void SplashScreen(@org.jetbrains.annotations.NotNull()
    com.manekelsa.viewmodel.AuthViewModel authViewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLoggedIn, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLoggedOut) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LoginScreen(@org.jetbrains.annotations.NotNull()
    com.manekelsa.viewmodel.AuthViewModel viewModel, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLoggedIn) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void OnboardingScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onFindWorkers, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRegisterWorker) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void HomeScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onWorkerClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRegisterWorker, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onProfile, @org.jetbrains.annotations.NotNull()
    com.manekelsa.viewmodel.HomeViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SkillChips(com.manekelsa.model.SkillCategory selected, kotlin.jvm.functions.Function1<? super com.manekelsa.model.SkillCategory, kotlin.Unit> onSelect) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final androidx.compose.material3.SelectableChipColors tabColors() {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WorkerRegistrationScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone, @org.jetbrains.annotations.NotNull()
    com.manekelsa.viewmodel.WorkerFormViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PhotoPickerPreview(android.net.Uri photoUri, kotlin.jvm.functions.Function0<kotlin.Unit> onPick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void WorkerDetailsScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onEdit, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDeleted, @org.jetbrains.annotations.NotNull()
    com.manekelsa.viewmodel.WorkerDetailsViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void InfoRow(androidx.compose.ui.graphics.vector.ImageVector icon, java.lang.String text) {
    }
    
    private static final void openWhatsApp(android.content.Context context, com.manekelsa.model.Worker worker) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ProfileScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLogout, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onAdmin, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRegisterWorker, @org.jetbrains.annotations.NotNull()
    com.manekelsa.viewmodel.ProfileViewModel viewModel) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void AdminScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    com.manekelsa.viewmodel.AdminViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StateMessage(com.manekelsa.model.UiState<?> state) {
    }
}