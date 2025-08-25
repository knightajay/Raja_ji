package com.example.rajaji.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.rajaji.R
import com.example.rajaji.databinding.FragmentProfileBinding
import com.example.rajaji.model.usermodel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
class ProfileFragment : Fragment() {
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()
    private lateinit var binding: FragmentProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        saveUserdata()
        binding.apply {
            nameofuser.isEnabled = false
            emailofuser.isEnabled = false
            addressofuser.isEnabled = false
            contactofuser.isEnabled = false
            binding.editbutton.setOnClickListener {
                nameofuser.isEnabled = !nameofuser.isEnabled
                emailofuser.isEnabled = !emailofuser.isEnabled
                addressofuser.isEnabled = !addressofuser.isEnabled
                contactofuser.isEnabled = !contactofuser.isEnabled

            }
        }
        binding.saveinformation.setOnClickListener {
            val name = binding.nameofuser.text.toString()
            val address = binding.addressofuser.text.toString()
            val contactnumber = binding.contactofuser.text.toString()
            val email = binding.emailofuser.text.toString()
            updateuserdata(name, address, contactnumber, email)
        }

        return binding.root

    }

    private fun updateuserdata(
        name: String,
        address: String,
        contactnumber: String,
        email: String
    ) {
        val userId = auth.currentUser?.uid
        if (userId != null) {
            val userreference = database.getReference("user").child(userId)
            val userdata = hashMapOf(
                "name" to name,
                "address" to address,
                "email" to email,
                "contactnumber" to contactnumber,
            )
            userreference.setValue(userdata).addOnSuccessListener {
                Toast.makeText(requireContext(), "Profile update successfully", Toast.LENGTH_SHORT)
                    .show()

            }.addOnFailureListener {
                Toast.makeText(requireContext(), "Profile update Failed", Toast.LENGTH_SHORT).show()

            }
        }
    }

    private fun saveUserdata() {

        val userId = auth.currentUser?.uid
        if (userId != null) {
            val userReference = database.getReference("user").child(userId)
            userReference.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val userprofile = snapshot.getValue(usermodel::class.java)
                        if (userprofile != null) {
                            binding.nameofuser.setText(userprofile.name)
                            binding.addressofuser.setText(userprofile.address)
                            binding.contactofuser.setText(userprofile.contactnumber)
                            binding.emailofuser.setText(userprofile.email)
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    TODO("Not yet implemented")
                }

            })
        }
    }

}