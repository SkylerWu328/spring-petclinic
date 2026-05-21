/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.samples.petclinic.system;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.Pet;
import org.springframework.samples.petclinic.owner.PetType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class WelcomeController {

	private final OwnerRepository ownerRepository;

	public WelcomeController(OwnerRepository ownerRepository) {
		this.ownerRepository = ownerRepository;
	}

	@GetMapping("/")
	public String welcome(Model model) {
		// Fetch all owners with their pets
		List<Owner> owners = this.ownerRepository.findAll();
		List<PetDTO> allPets = new ArrayList<>();

		// Collect all pets from all owners
		for (Owner owner : owners) {
			for (Pet pet : owner.getPets()) {
				allPets.add(new PetDTO(pet, owner.getId()));
			}
		}

		model.addAttribute("pets", allPets);
		return "welcome";
	}

	public static class PetDTO {

		private final Pet pet;

		private final Integer ownerId;

		public PetDTO(Pet pet, Integer ownerId) {
			this.pet = pet;
			this.ownerId = ownerId;
		}

		public Pet getPet() {
			return this.pet;
		}

		public Integer getOwnerId() {
			return this.ownerId;
		}

		public String getName() {
			return this.pet.getName();
		}

		public LocalDate getBirthDate() {
			return this.pet.getBirthDate();
		}

		public PetType getType() {
			return this.pet.getType();
		}

	}

}
