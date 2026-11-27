package com.example.petcare.ui.user.profile

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import androidx.core.net.toUri
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.appcompat.content.res.AppCompatResources
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.petcare.R
import com.example.petcare.constant.OtherMenu
import com.example.petcare.databinding.FragmentProfileBinding
import com.example.petcare.helper.showToast
import com.example.petcare.preferences.SchedulePreferences
import com.example.petcare.scheduleDataStore
import com.example.petcare.ui.main.schedule.ScheduleVMFactory
import com.example.petcare.ui.main.schedule.ScheduleViewModel
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class ProfileFragment : Fragment(), View.OnClickListener {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val scheduleViewModel by activityViewModels<ScheduleViewModel>() {
        ScheduleVMFactory(SchedulePreferences(requireActivity().scheduleDataStore))
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnEditProfile.setOnClickListener(this)

        setUserInformation()
        setOtherList()
    }

    override fun onClick(view: View) {
        when (view) {
            binding.btnEditProfile -> {
                val go = ProfileFragmentDirections.actionActionProfileToEditProfileFragment()
                findNavController().navigate(go)
            }
        }
    }

    private fun setUserInformation() {
        Firebase.auth.currentUser?.let { user: FirebaseUser ->
            val emptyImage =
                AppCompatResources.getDrawable(requireActivity(), R.drawable.ic_avatar_24)
            binding.apply {
                tvProfileEmail.text = user.email
                tvProfileName.text = user.displayName
                Glide.with(requireActivity()).load(user.photoUrl ?: emptyImage).into(circleImageView)
            }
        }
    }

    private fun setOtherList() {
        val actions = mutableListOf<Pair<String, () -> Unit>>()
        actions.add(OtherMenu.PetShop.string to {
            val go = ProfileFragmentDirections.actionActionProfileToPetShopListFragment()
            findNavController().navigate(go)
        })
        addWebAction(actions, R.string.privacy_policy, R.string.release_privacy_policy_url)
        addWebAction(actions, R.string.request_account_deletion, R.string.release_account_deletion_url)
        actions.add(OtherMenu.Logout.string to { logout() })

        binding.listView.adapter = ArrayAdapter(
            requireActivity(), android.R.layout.simple_list_item_1, actions.map { it.first }
        )
        binding.listView.setOnItemClickListener { _, _, position, _ ->
            actions[position].second()
        }
    }

    private fun addWebAction(
        actions: MutableList<Pair<String, () -> Unit>>,
        label: Int,
        url: Int
    ) {
        val uri = getString(url).toUri()
        if (uri.scheme != "https" || uri.host.isNullOrBlank()) return

        actions.add(getString(label) to {
            try {
                startActivity(Intent(Intent.ACTION_VIEW, uri))
            } catch (_: ActivityNotFoundException) {
                showToast(getString(R.string.no_browser_available))
            }
        })
    }

    private fun logout() {
        Firebase.auth.signOut()
        val go = ProfileFragmentDirections.actionGlobalLoginFragment()
        findNavController().navigate(go)
        scheduleViewModel.setHasLogout()
        Log.d(TAG, "onClick: LOGOUT SUCCESS")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "Profile Fragment"
    }
}